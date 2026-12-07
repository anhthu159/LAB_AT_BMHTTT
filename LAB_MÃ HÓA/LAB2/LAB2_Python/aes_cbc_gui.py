"""LAB 2, bài nâng cao 02. Mở giao diện hoặc chạy với --self-test."""

import argparse
import base64
import binascii
import secrets
import tkinter as tk
from pathlib import Path
from tkinter import filedialog, messagebox, ttk

from cryptography.hazmat.primitives import padding
from cryptography.hazmat.primitives.ciphers import Cipher, algorithms, modes


def new_key() -> str:
    return base64.b64encode(secrets.token_bytes(32)).decode("ascii")


def new_iv() -> str:
    return base64.b64encode(secrets.token_bytes(16)).decode("ascii")


def _decode(value: str, field: str, size: int | None = None) -> bytes:
    try:
        data = base64.b64decode(value.strip(), validate=True)
    except (binascii.Error, ValueError) as error:
        raise ValueError(f"{field} phải là Base64 hợp lệ.") from error
    if size is not None and len(data) != size:
        raise ValueError(f"{field} phải đúng {size} byte.")
    return data


def _ciphertext(value: str) -> bytes:
    data = _decode(value, "Ciphertext")
    if not data or len(data) % 16:
        raise ValueError("Bản mã CBC phải có độ dài là bội số dương của 16 byte.")
    return data


def _cipher(key_b64: str, iv_b64: str) -> Cipher:
    return Cipher(algorithms.AES(_decode(key_b64, "Key", 32)), modes.CBC(_decode(iv_b64, "IV", 16)))


def encrypt_text(plaintext: str, key_b64: str, iv_b64: str) -> str:
    padder = padding.PKCS7(128).padder()
    data = padder.update(plaintext.encode("utf-8")) + padder.finalize()
    enc = _cipher(key_b64, iv_b64).encryptor()
    return base64.b64encode(enc.update(data) + enc.finalize()).decode("ascii")


def decrypt_text(ciphertext_b64: str, key_b64: str, iv_b64: str) -> str:
    data = _ciphertext(ciphertext_b64)
    dec = _cipher(key_b64, iv_b64).decryptor()
    padded = dec.update(data) + dec.finalize()
    try:
        unpadder = padding.PKCS7(128).unpadder()
        return (unpadder.update(padded) + unpadder.finalize()).decode("utf-8")
    except ValueError as error:
        raise ValueError("Giải mã thất bại. Hãy kiểm tra Key, IV và bản mã.") from error


def format_cipher_file(iv_b64: str, ciphertext_b64: str) -> str:
    _decode(iv_b64, "IV", 16)
    _ciphertext(ciphertext_b64)
    return f"IV={iv_b64.strip()}\n{ciphertext_b64.strip()}\n"


def parse_cipher_file(content: str) -> tuple[str, str]:
    lines = content.strip().splitlines()
    if len(lines) != 2 or not lines[0].startswith("IV="):
        raise ValueError("Tệp cần hai dòng, dòng đầu là IV=... và dòng thứ hai là bản mã.")
    iv, ciphertext = lines[0][3:].strip(), lines[1].strip()
    _decode(iv, "IV", 16)
    _ciphertext(ciphertext)
    return iv, ciphertext


class App(tk.Tk):
    def __init__(self):
        super().__init__()
        self.title("AES-CBC Python - LAB 2")
        self.resizable(False, False)
        self.key = tk.StringVar()
        self.iv = tk.StringVar()
        self.status = tk.StringVar(value="Bấm Generate Key và Generate IV trước.")

        frame = ttk.Frame(self, padding=16)
        frame.grid()
        ttk.Label(
            frame, text="BÀI NÂNG CAO 02 - AES-256-CBC (PYTHON)", font=("Segoe UI", 14, "bold")
        ).grid(row=0, column=0, columnspan=3, sticky="w", pady=(0, 10))

        ttk.Label(frame, text="Plaintext:").grid(row=1, column=0, sticky="nw", padx=(0, 8))
        self.plain = tk.Text(frame, width=66, height=5, wrap="word")
        self.plain.grid(row=1, column=1, columnspan=2, sticky="ew", pady=4)
        ttk.Label(frame, text="Key (Base64):").grid(row=2, column=0, sticky="w")
        ttk.Entry(frame, textvariable=self.key, width=59).grid(row=2, column=1, sticky="ew", pady=4)
        ttk.Button(frame, text="Generate Key", command=self.generate_key).grid(row=2, column=2, sticky="ew", padx=(8, 0))
        ttk.Label(frame, text="IV (Base64):").grid(row=3, column=0, sticky="w")
        ttk.Entry(frame, textvariable=self.iv, width=59).grid(row=3, column=1, sticky="ew", pady=4)
        ttk.Button(frame, text="Generate IV", command=self.generate_iv).grid(row=3, column=2, sticky="ew", padx=(8, 0))
        ttk.Label(frame, text="Ciphertext:").grid(row=4, column=0, sticky="nw")
        self.cipher = tk.Text(frame, width=66, height=5, wrap="char")
        self.cipher.grid(row=4, column=1, columnspan=2, sticky="ew", pady=4)

        buttons = ttk.Frame(frame)
        buttons.grid(row=5, column=1, columnspan=2, sticky="w", pady=8)
        for text, action in [
            ("Encrypt", self.encrypt), ("Decrypt", self.decrypt), ("Save File", self.save), ("Open File", self.open)
        ]:
            ttk.Button(buttons, text=text, command=action).pack(side="left", padx=(0, 8))
        ttk.Label(frame, textvariable=self.status, wraplength=490).grid(row=6, column=1, columnspan=2, sticky="w")
        self.plain.focus_set()

    @staticmethod
    def _get(widget):
        return widget.get("1.0", "end-1c")

    @staticmethod
    def _put(widget, value):
        widget.delete("1.0", "end")
        widget.insert("1.0", value)
        widget.see("1.0")

    def generate_key(self):
        self.key.set(new_key())
        self.status.set("Đã tạo Key ngẫu nhiên 32 byte.")

    def generate_iv(self):
        self.iv.set(new_iv())
        self.status.set("Đã tạo IV ngẫu nhiên 16 byte. Tạo IV mới cho lần mã hóa tiếp theo.")

    def encrypt(self):
        try:
            result = encrypt_text(self._get(self.plain), self.key.get(), self.iv.get())
            self._put(self.cipher, result)
            self.status.set(f"Đã mã hóa AES-CBC. Bản mã thô dài {len(_ciphertext(result))} byte.")
        except ValueError as error:
            messagebox.showerror("Mã hóa thất bại", str(error), parent=self)

    def decrypt(self):
        try:
            result = decrypt_text(self._get(self.cipher), self.key.get(), self.iv.get())
            self._put(self.plain, result)
            self.status.set(f"Đã giải mã AES-CBC. Văn bản dài {len(result)} ký tự.")
        except ValueError as error:
            messagebox.showerror("Giải mã thất bại", str(error), parent=self)

    def save(self):
        try:
            content = format_cipher_file(self.iv.get(), self._get(self.cipher))
            selected = filedialog.asksaveasfilename(
                parent=self, defaultextension=".txt", initialfile="aes_cbc_ciphertext.txt",
                filetypes=[("Text file", "*.txt")]
            )
            if selected:
                Path(selected).write_text(content, encoding="utf-8")
                self.status.set(f"Đã lưu IV và bản mã vào {Path(selected).name}.")
        except (ValueError, OSError) as error:
            messagebox.showerror("Lỗi lưu tệp", str(error), parent=self)

    def open(self):
        selected = filedialog.askopenfilename(parent=self, filetypes=[("Text file", "*.txt")])
        if selected:
            try:
                iv, ciphertext = parse_cipher_file(Path(selected).read_text(encoding="utf-8-sig"))
                self.iv.set(iv)
                self._put(self.cipher, ciphertext)
                self.status.set("Đã mở tệp và khôi phục IV. Nhập đúng Key rồi bấm Decrypt.")
            except (ValueError, OSError) as error:
                messagebox.showerror("Lỗi mở tệp", str(error), parent=self)


def self_test():
    key = new_key()
    long_text = "Văn bản dài tiếng Việt có dấu. " * 200
    for text in ["Xin chào AES-CBC", "", "1234567890123456", long_text]:
        iv = new_iv()
        result = encrypt_text(text, key, iv)
        restored_iv, restored_ciphertext = parse_cipher_file(format_cipher_file(iv, result))
        if decrypt_text(restored_ciphertext, key, restored_iv) != text:
            raise AssertionError("Mã hóa và giải mã không khôi phục đúng văn bản.")
    # Dùng đầu vào cố định để ca sai khóa luôn có cùng kết quả.
    fixed_key = base64.b64encode(bytes(32)).decode("ascii")
    wrong_key = base64.b64encode(bytes([1]) * 32).decode("ascii")
    fixed_iv = base64.b64encode(bytes(16)).decode("ascii")
    result = encrypt_text("abc", fixed_key, fixed_iv)
    if len(_ciphertext(result)) != 16:
        raise AssertionError("Ba byte đầu vào phải tạo một khối CBC 16 byte.")
    try:
        decrypt_text(result, wrong_key, fixed_iv)
    except ValueError:
        pass
    else:
        raise AssertionError("Ca kiểm thử sai khóa phải phát sinh lỗi.")
    print(f"SELF-TEST OK: 4 thông điệp, văn bản dài {len(long_text)} ký tự, tệp IV và ca sai khóa.")


if __name__ == "__main__":
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("--self-test", action="store_true")
    if parser.parse_args().self_test:
        self_test()
    else:
        App().mainloop()
