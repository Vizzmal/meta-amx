SRC_URI = "git://gitlab.com/prpl-foundation/components/ambiorix/libraries/libamxo.git;protocol=https;nobranch=1"

SRCREV = "v4.2.6"
SRCREV_kirkstone = "fe85cdefea7cbe85a643b92f37a106037a3396ba"
S = "${WORKDIR}/git"
inherit pkgconfig config-ambiorix

SUMMARY = "Ambiorix Object Definition Language library"
LICENSE += "SAH & BSD-2-Clause-Patent"
LIC_FILES_CHKSUM += "file://LICENSE;md5=6985054d3f2d7dbde00e278406c8cda2"

COMPONENT = "libamxo"

DEPENDS += "libamxc libamxp libamxd libamxs bison-native flex-native"
RDEPENDS_${PN} += "libamxc libamxp libamxd libamxs"

FILES_${PN}-dev += "${INCLUDEDIR}/amxo/*.h"
FILES_${PN} += "${LIBDIR}/${COMPONENT}${SOLIBS}"
FILES_${PN}-dev += "${LIBDIR}/${COMPONENT}${SOLIBSDEV}"
