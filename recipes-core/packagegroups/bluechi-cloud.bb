SUMMARY = "Eclipse BlueChi Orchestration Integration"
DESCRIPTION = "Include BlueChi orchestration components in SOAFEE"
LICENSE = "MIT"
SRC_URI = ""

inherit packagegroup features_check

REQUIRED_DISTRO_FEATURES += "systemd overlayfs"

RDEPENDS:${PN} += "\ 
    ${VIRTUAL-RUNTIME_container_engine} \
    bluechi \
"
