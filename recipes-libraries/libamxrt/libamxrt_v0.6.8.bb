SRC_URI = "git://gitlab.com/prpl-foundation/components/ambiorix/libraries/libamxrt.git;protocol=https;nobranch=1"

SRCREV = "67bbbad41caec991a3bd7b3d1d6939e4d0a4c70a"

S = "${WORKDIR}/git"
inherit pkgconfig config-ambiorix

SUMMARY = "Common patterns implementation"
LICENSE += "BSD-2-Clause-Patent"
LIC_FILES_CHKSUM += "file://LICENSE;md5=f8eaa5ae328592b1346db42ce2936d90"

COMPONENT = "libamxrt"

DEPENDS += "libamxc libamxp libamxd libamxb libamxo libamxj libcap-ng libevent"
RDEPENDS_${PN} += "libamxc libamxp libamxd libamxb libamxo libamxj libcap-ng libevent"

FILES_${PN}-dev += "${INCLUDEDIR}/amxrt/*.h"
FILES_${PN} += "${LIBDIR}/${COMPONENT}${SOLIBS}"
FILES_${PN}-dev += "${LIBDIR}/${COMPONENT}${SOLIBSDEV}"

