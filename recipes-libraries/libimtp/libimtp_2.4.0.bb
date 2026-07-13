SUMMARY = "IMTP library: USP endpoints over Unix domain socket (TLV protocol)"
DESCRIPTION = "Shared library for internal USP endpoint connections over Unix sockets; builds libimtp.so from src/makefile."
HOMEPAGE = "https://gitlab.com/prpl-foundation/components/core/libraries/libimtp"
SECTION = "libs"

LICENSE = "BSD-2-Clause-Patent"
LIC_FILES_CHKSUM = "file://LICENSE;md5=bb005226550a047f93eb1924998c2c2f"

FILESEXTRAPATHS:prepend := "${THISDIR}/files:"

SRC_URI = "git://gitlab.com/prpl-foundation/components/core/libraries/libimtp.git;protocol=https;nobranch=1;"
SRC_URI += "file://0001-libimtp-treat-EAGAIN-as-non-fatal-on-nonblocking-reads.patch"
SRCREV = "v2.4.0"
SRCREV_kirkstone = "8b385af6c533d82cb2800e5cf8f44bfcb9c6d780"

S = "${WORKDIR}/git"

inherit pkgconfig config-ambiorix

COMPONENT = "libimtp"

DEPENDS = " \
    m4-native \
    libamxc \
    libsahtrace \
    uriparser \
"

RDEPENDS:${PN} = " \
    libamxc \
    libsahtrace \
    uriparser \
"
FILES:${PN} += "${libdir}/libimtp.so.*"
FILES:${PN}-dev += "${includedir}/imtp/*.h"
