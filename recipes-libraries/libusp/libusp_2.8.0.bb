SUMMARY = "USP library: protobuf messages to Ambiorix variants"
DESCRIPTION = "Shared library that converts USP protobuf messages to amx variants; builds libusp.so from src/makefile."
HOMEPAGE = "https://gitlab.com/prpl-foundation/components/core/libraries/libusp"
SECTION = "libs"

LICENSE = "BSD-2-Clause-Patent & BSD-3-Clause"
LIC_FILES_CHKSUM = "file://LICENSE.BSD;md5=f8eaa5ae328592b1346db42ce2936d90 \
                    file://LICENSE.OBUSPA;md5=b6bcc7e24e615c6905dbf9c87f4a62d8"

SRC_URI = "git://gitlab.com/prpl-foundation/components/core/libraries/libusp.git;protocol=https;nobranch=1;"
SRCREV = "v2.8.0"
SRCREV_kirkstone = "35ea79fed2c48a4d062feb9dc4841dd7e1484151"

S = "${WORKDIR}/git"

inherit pkgconfig config-ambiorix

COMPONENT = "libusp"

DEPENDS = " \
    m4-native \
    libamxc \
    libamxj \
    libamxd \
    libsahtrace \
    libuspprotobuf \
"

RDEPENDS:${PN} = " \
    libamxc \
    libamxj \
    libamxd \
    libsahtrace \
    libuspprotobuf \
"
FILES:${PN} += "${libdir}/libusp.so.*"
FILES:${PN}-dev += "${includedir}/usp/*.h"
