SRC_URI = "git://gitlab.com/prpl-foundation/components/ambiorix/libraries/libamxrt.git;protocol=https;nobranch=1"

SRCREV = "v0.3.4"
SRCREV_kirkstone = "53e031c35338bc21e86a8a0dfc6e71d122dfa7ed"
S = "${WORKDIR}/git"
inherit pkgconfig config-ambiorix

SUMMARY = "Common patterns implementation"
LICENSE += "SAH & BSD-2-Clause-Patent"
LIC_FILES_CHKSUM += "file://LICENSE;md5=6985054d3f2d7dbde00e278406c8cda2"

COMPONENT = "libamxrt"

DEPENDS += "libamxc libamxp libamxd libamxb libamxo libamxj libcap-ng yajl libevent"
RDEPENDS_${PN} += "libamxc libamxp libamxd libamxb libamxo libamxj libcap-ng yajl libevent"

FILES_${PN}-dev += "${INCLUDEDIR}/amxrt/*.h"
FILES_${PN} += "${LIBDIR}/${COMPONENT}${SOLIBS}"
FILES_${PN}-dev += "${LIBDIR}/${COMPONENT}${SOLIBSDEV}"

