import os
import urllib.request

base_dir = os.getcwd()

urls = {
    "mvnw": "https://raw.githubusercontent.com/takari/maven-wrapper/master/mvnw",
    "mvnw.cmd": "https://raw.githubusercontent.com/takari/maven-wrapper/master/mvnw.cmd",
}

# Download scripts
for name, url in urls.items():
    print(f"Downloading {name}...")
    try:
        urllib.request.urlretrieve(url, os.path.join(base_dir, name))
        print(f"Downloaded {name}")
    except Exception as e:
        print(f"Failed to download {name}: {e}")

print("Done.")