SRC_URI = "git://gitlab.com/prpl-foundation/components/core/libraries/libprotobuf.git;protocol=https;nobranch=1"

SRCREV = "170b0a60d79b74a6808d386bdcaf7c2897aa4a4b"
S = "${WORKDIR}/git"
inherit pkgconfig config-ambiorix

SUMMARY = "USP protobuf protocols"
LICENSE = "Broadband | Forum"
LIC_FILES_CHKSUM = "file://LICENSE;md5=f327b882d63b048b71ed6d120cd0c19a"

COMPONENT = "libprotobuf"

DEPENDS += "protobuf-c protobuf-native protobuf-c-native"

FILES_${PN}-dev += "${INCLUDEDIR}/uspprotobuf/*.h"
FILES_${PN} += "${LIBDIR}/libuspprotobuf${SOLIBS}"
FILES_${PN}-dev += "${LIBDIR}/libuspprotobuf${SOLIBSDEV}"
