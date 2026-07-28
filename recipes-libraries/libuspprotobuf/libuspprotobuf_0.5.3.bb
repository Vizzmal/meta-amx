SUMMARY = "USP protobuf: generated C API from BBF .proto definitions"
DESCRIPTION = "Builds libuspprotobuf.so from generated protobuf-c sources (usp-msg / usp-record)."
HOMEPAGE = "https://gitlab.com/prpl-foundation/components/core/libraries/libprotobuf"
SECTION = "libs"

LICENSE = "BSD-3-Clause"
LIC_FILES_CHKSUM = "file://LICENSE;md5=f327b882d63b048b71ed6d120cd0c19a"

SRC_URI = "git://gitlab.com/prpl-foundation/components/core/libraries/libprotobuf.git;protocol=https;nobranch=1;"
SRCREV = "v0.5.3"
SRCREV_kirkstone = "170b0a60d79b74a6808d386bdcaf7c2897aa4a4b"

S = "${WORKDIR}/git"

inherit pkgconfig config-ambiorix

COMPONENT = "libuspprotobuf"

DEPENDS = " \
    m4-native \
    protobuf-native \
    protobuf-c-native \
    protobuf-c \
"

RDEPENDS:${PN} = "protobuf-c"

FILES:${PN} += "${libdir}/libuspprotobuf.so.*"
FILES:${PN}-dev += "${includedir}/uspprotobuf/*.h"
