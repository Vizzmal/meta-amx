

SRC_URI = "git://gitlab.com/prpl-foundation/components/ambiorix/applications/amx-cli.git;protocol=https;nobranch=1"
SRCREV = "7c3eb3d6406bc6efebc0099b6a0add7ace1ab76c"
S = "${WORKDIR}/git"
inherit pkgconfig config-ambiorix

SUMMARY = "Ambiorix interactive CLI"
LICENSE = "BSD-2-Clause-Patent"
LIC_FILES_CHKSUM = "file://LICENSE;md5=cd9db409406fd4c7234d852479547016"

COMPONENT = "amx-cli"

DEPENDS += "libamxc libamxp libamxt libamxm libamxo libamxj libevent yajl"
RDEPENDS_${PN} += "mod-ba-cli"

FILES_${PN} += "${BINDIR}/${COMPONENT}"
FILES_${PN} += "/etc/amx/cli/amx-cli.conf"
FILES_${PN} += "/etc/amx/cli/amx-cli.init"
