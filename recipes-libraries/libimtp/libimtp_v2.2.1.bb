SRC_URI = "git://gitlab.com/prpl-foundation/components/core/libraries/libimtp.git;protocol=https;nobranch=1"

SRCREV = "038d2133b05e4b35a48446428e33b75a5f6df950"
S = "${WORKDIR}/git"
inherit pkgconfig config-ambiorix

SUMMARY = "USP IMTP management library"
LICENSE = "BSD-2-Clause-Patent"
LIC_FILES_CHKSUM = "file://LICENSE;md5=cd9db409406fd4c7234d852479547016"

COMPONENT = "libimtp"

DEPENDS += "libamxc libsahtrace uriparser"

FILES_${PN}-dev += "${INCLUDEDIR}/imtp/*.h"
FILES_${PN} += "${LIBDIR}/${COMPONENT}${SOLIBS}"
FILES_${PN}-dev += "${LIBDIR}/${COMPONENT}${SOLIBSDEV}"
