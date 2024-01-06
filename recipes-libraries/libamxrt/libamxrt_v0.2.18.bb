
SRC_URI = "git://gitlab.com/prpl-foundation/components/ambiorix/libraries/libamxrt.git;protocol=https;nobranch=1"
SRCREV = "v0.2.18"
S = "${WORKDIR}/git"
inherit pkgconfig config-ambiorix

SUMMARY = "Common patterns implementation"
LICENSE += "SAH & BSD-2-Clause-Patent"
LIC_FILES_CHKSUM += "file://LICENSE;md5=6985054d3f2d7dbde00e278406c8cda2"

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

