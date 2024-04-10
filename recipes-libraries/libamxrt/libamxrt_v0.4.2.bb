
SRC_URI = "git://gitlab.com/prpl-foundation/components/ambiorix/libraries/libamxrt.git;protocol=https;nobranch=1"
SRCREV = "v0.4.2"
S = "${WORKDIR}/git"
inherit pkgconfig config-ambiorix

SUMMARY = "Common patterns implementation"
LICENSE += "BSD-2-Clause-Patent"
LIC_FILES_CHKSUM += "file://LICENSE;md5=cd9db409406fd4c7234d852479547016"

COMPONENT = "libamxrt"


DEPENDS += "libamxc"
#DEPENDS += "libamxm"
DEPENDS += "libamxp"
#DEPENDS += "libamxt"
DEPENDS += "libamxd"
DEPENDS += "libamxb"
DEPENDS += "libamxo"
DEPENDS += "libamxj"
DEPENDS += "libcap-ng yajl libevent"

RDEPENDS_${PN} += "libamxc"
#RDEPENDS_${PN} += "libamxm"
RDEPENDS_${PN} += "libamxp"
#RDEPENDS_${PN} += "libamxt"
RDEPENDS_${PN} += "libamxd"
RDEPENDS_${PN} += "libamxb"
RDEPENDS_${PN} += "libamxo"
RDEPENDS_${PN} += "libamxj"
RDEPENDS_${PN} += "libcap-ng yajl libevent"

FILES_${PN}-dev += "${INCLUDEDIR}/amxrt/*.h"
FILES_${PN} += "${LIBDIR}/${COMPONENT}${SOLIBS}"
FILES_${PN}-dev += "${LIBDIR}/${COMPONENT}${SOLIBSDEV}"

