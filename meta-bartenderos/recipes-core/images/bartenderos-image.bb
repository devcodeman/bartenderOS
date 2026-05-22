SUMMARY = "BartenderOS base image"
DESCRIPTION = "Custom embedded Linux image for BartenderOS"
LICENSE = "MIT"

inherit core-image

IMAGE_FEATURES += "ssh-server-openssh splash"

IMAGE_INSTALL:append = " \
    packagegroup-core-boot \
    systemd \
    systemd-analyze \
    openssh \
    networkmanager \
    networkmanager-nmcli \
    wpa-supplicant \
    hostapd \
    dnsmasq \
    wireless-regdb-static \
    i2c-tools \
    python3 \
    python3-pip \
    python3-venv \
    bash \
    nano \
    htop \
    less \
    psplash \
"

IMAGE_FSTYPES += "wic.bz2"