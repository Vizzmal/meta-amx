SUMMARY = "Library for setting up and managing IMTP connections (USP)"
DESCRIPTION = "Shared library for USP/IMTP stacks; builds libuspi.so from src/makefile."
HOMEPAGE = "https://gitlab.com/prpl-foundation/components/core/libraries/libuspi"
SECTION = "libs"

LICENSE = "BSD-2-Clause-Patent"
LIC_FILES_CHKSUM = "file://LICENSE;md5=f8eaa5ae328592b1346db42ce2936d90"

SRC_URI = "git://gitlab.com/prpl-foundation/components/core/libraries/libuspi.git;protocol=https;nobranch=1;"
SRCREV = "v1.4.0"
SRCREV_kirkstone = "0b98f0e90c68a436127ee6db5262bfdd78b10fd9"

S = "${WORKDIR}/git"

inherit pkgconfig config-ambiorix

COMPONENT = "libuspi"

DEPENDS = " \
    m4-native \
    libamxc \
    libamxp \
    libamxd \
    libamxb \
    libsahtrace \
    libimtp \
    libusp \
"

RDEPENDS:${PN} = " \
    libamxc \
    libamxp \
    libamxd \
    libamxb \
    libsahtrace \
    libimtp \
    libusp \
"
FILES:${PN} += "${libdir}/libuspi.so.*"
FILES:${PN}-dev += "${includedir}/uspi/*.h"
