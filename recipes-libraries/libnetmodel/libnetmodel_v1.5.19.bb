SRC_URI = "git://gitlab.com/prpl-foundation/components/core/libraries/libnetmodel.git;protocol=https;nobranch=1;"

SRCREV = "v1.5.19"
SRCREV_kirkstone = "170e342e55ce4973d88787e7538f347040b839cf"
S = "${WORKDIR}/git"
inherit pkgconfig config-ambiorix  

SUMMARY = "libnetmodel"
LICENSE = "BSD-2-Clause-Patent.txt"
LIC_FILES_CHKSUM = "file://LICENSE;md5=cd9db409406fd4c7234d852479547016"

COMPONENT = "libnetmodel"

DEPENDS = "libamxc libamxp libamxd libamxb libamxo libamxs libsahtrace"
RDEPENDS_${PN} = "libamxc libamxp libamxd libamxb libamxo libamxs libsahtrace"

do_configure[noexec] = "1"

do_install_append() {
    rm -f ${D}${libdir}/${COMPONENT}.a
}

FILES_SOLIBSDEV = ""

FILES_${PN}-dev += "${includedir}/netmodel/*.h"
FILES_${PN} += "${libdir}/${COMPONENT}${SOLIBSDEV}"
FILES_${PN} += "${libdir}/${COMPONENT}${SOLIBS}"

INSANE_SKIP:${PN} += "dev-so"
