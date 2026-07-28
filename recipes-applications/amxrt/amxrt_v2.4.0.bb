SRC_URI = "git://gitlab.com/prpl-foundation/components/ambiorix/applications/amxrt.git;protocol=https;nobranch=1"

SRCREV = "51131fe0f575ea10d92a4723bf5d55a1ac601904"
S = "${WORKDIR}/git"
inherit pkgconfig config-ambiorix

SUMMARY = "Data model runtime"
LICENSE += "BSD-2-Clause-Patent"
LIC_FILES_CHKSUM += "file://LICENSE;md5=f8eaa5ae328592b1346db42ce2936d90"

COMPONENT = "amxrt"

DEPENDS += "libamxc libamxb libamxd libamxj libamxp libamxo libamxrt libevent yajl"
RDEPENDS_${PN} += "libamxc libamxb libamxd libamxj libamxp libamxo libamxrt libevent yajl"

FILES_${PN} += " \
    ${BINDIR}/${COMPONENT} \
    ${libdir}/amx/scripts/amx_init_functions.sh \
"
