FILESEXTRAPATHS:prepend := "${THISDIR}/${PN}:"

SRC_URI += "file://001-mod-ba-cli-autoconnect.patch"
SRC_URI += "file://002-mod-ba-cli-no-logo.patch"
SRC_URI += "file://003-mod-ba-cli-configurable-timeout.patch"
SRC_URI += "file://004-mod-ba-cli-invalid-path-check.patch"
SRC_URI += "file://005-mod-ba-cli-rbus-variables.patch"
