FILESEXTRAPATHS:prepend := "${THISDIR}/files:"

SPLASH_IMAGES = "file://bartenderos-splash.png;outsuffix=default"

EXTRA_OECONF += "--disable-startup-msg --enable-img-fullscreen"