SRC_URI = "git://gitlab.com/prpl-foundation/components/core/libraries/libusp.git;protocol=https;nobranch=1"

SRCREV = "cbf4129835eb5895e4327bec2343f2f5425d6842"
S = "${WORKDIR}/git"
inherit pkgconfig config-ambiorix

SUMMARY = "USP protobuf translation library"
LICENSE = "BSD-2-Clause-Patent"
LIC_FILES_CHKSUM = "file://LICENSE.BSD2;md5=cd9db409406fd4c7234d852479547016"

COMPONENT = "libusp"

DEPENDS += "libamxc libamxj libamxd libsahtrace libprotobuf"

FILES_${PN}-dev += "${INCLUDEDIR}/usp/*.h"
FILES_${PN} += "${LIBDIR}/${COMPONENT}${SOLIBS}"
FILES_${PN}-dev += "${LIBDIR}/${COMPONENT}${SOLIBSDEV}"
