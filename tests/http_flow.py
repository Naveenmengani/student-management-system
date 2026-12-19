"""Exercise a freshly packaged Spring Boot application on loopback."""
import json
from urllib.error import HTTPError
from urllib.request import Request, urlopen

BASE = "http://127.0.0.1:8090/api/students"
original = {"name": "Asha Rao", "dept": "Information Technology", "email": "asha@example.com", "dob": "2004-05-12"}
updated = original | {"email": "asha.rao@example.com", "dept": "Computer Science"}


def request(method, status, path="", data=None):
    payload = json.dumps(data).encode() if data is not None else None
    req = Request(BASE + path, data=payload, method=method,
                  headers={"Content-Type": "application/json"})
    try:
        response = urlopen(req, timeout=10)
    except HTTPError as error:
        response = error
    with response:
        body = response.read()
        assert response.status == status, (method, path, response.status, body)
        print(method, path or "/", response.status)
        return json.loads(body) if body and status < 400 else None


assert request("GET", 200) == []
for invalid in [{"email": "invalid"}, {"dob": "2999-01-01"}, {"dept": " "}]:
    request("POST", 400, data=original | invalid)
created = request("POST", 201, data=original)
path = "/" + str(created["id"])
assert request("GET", 200) == [created]
request("PUT", 200, path, updated)
saved = request("GET", 200, path)
assert saved == updated | {"id": created["id"]}, saved
request("DELETE", 204, path)
request("GET", 404, path)
request("DELETE", 404, path)
assert request("GET", 200) == []
