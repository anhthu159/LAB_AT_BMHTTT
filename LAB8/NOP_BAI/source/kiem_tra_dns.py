#!/usr/bin/env python3
"""Đối chiếu các câu trả lời DNS hợp lệ trong DNS-LAB từ một VM đã được xác nhận."""

import argparse
import shutil
import subprocess


def main():
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("--app-test", action="store_true", help="Kiểm tra thêm bản ghi được chuyển tiếp tới APP-TEST.")
    options = parser.parse_args()
    dig = shutil.which("dig")
    if dig is None:
        parser.exit(2, "Cần cài dig trên VM kiểm thử.\n")

    cases = [
        ("Forward A qua UDP", ("www.lab9.test", "A"), "172.16.6.10"),
        ("Reverse PTR qua UDP", ("-x", "10.9.0.100"), "victim.lab9.test."),
        ("Forward A qua TCP", ("www.lab9.test", "A", "+tcp"), "172.16.6.10"),
    ]
    if options.app_test:
        cases.append(("Forward tới APP-TEST", ("www.external.lab9.test", "A"), "172.16.6.10"))

    failures = 0
    for label, query, expected in cases:
        try:
            reply = subprocess.run(
                [dig, "@10.9.0.10", "+short", "+time=2", "+tries=1", *query],
                capture_output=True,
                text=True,
                timeout=5,
            )
        except subprocess.TimeoutExpired:
            print(f"FAIL {label}: quá thời gian chờ")
            failures += 1
            continue
        answers = [line.strip() for line in reply.stdout.splitlines() if line.strip()]
        passed = reply.returncode == 0 and answers == [expected]
        print(f"{'PASS' if passed else 'FAIL'} {label}: {', '.join(answers) or '(không có câu trả lời)'}")
        if not passed:
            failures += 1
            if reply.stderr.strip():
                print(reply.stderr.strip())
    return int(failures > 0)


if __name__ == "__main__":
    raise SystemExit(main())
