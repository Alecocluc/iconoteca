package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.DeployedCodeAlert: ImageVector
    get() {
        if (_DeployedCodeAlert != null) {
            return _DeployedCodeAlert!!
        }
        _DeployedCodeAlert = ImageVector.Builder(
            name = "DeployedCodeAlert",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 446f)
                lineTo(213f, 291f)
                lineTo(180f, 310f)
                lineTo(180f, 341f)
                lineTo(480f, 514f)
                lineTo(780f, 340f)
                lineTo(780f, 310f)
                lineTo(746f, 291f)
                lineTo(480f, 446f)
                close()
                moveTo(120f, 685f)
                lineTo(120f, 275f)
                lineTo(480f, 68f)
                lineTo(840f, 275f)
                lineTo(840f, 546f)
                quadTo(815f, 533f, 787f, 526.5f)
                quadTo(759f, 520f, 730f, 520f)
                quadTo(628f, 520f, 554f, 593.5f)
                quadTo(480f, 667f, 480f, 771f)
                quadTo(480f, 796f, 484.5f, 818.5f)
                quadTo(489f, 841f, 498f, 863f)
                lineTo(522f, 917f)
                lineTo(120f, 685f)
                close()
                moveTo(730f, 900f)
                quadTo(738f, 900f, 744f, 894.5f)
                quadTo(750f, 889f, 750f, 880f)
                quadTo(750f, 871f, 744f, 865.5f)
                quadTo(738f, 860f, 730f, 860f)
                quadTo(721f, 860f, 715.5f, 865.5f)
                quadTo(710f, 871f, 710f, 880f)
                quadTo(710f, 889f, 715.5f, 894.5f)
                quadTo(721f, 900f, 730f, 900f)
                close()
                moveTo(710f, 820f)
                lineTo(750f, 820f)
                lineTo(750f, 640f)
                lineTo(710f, 640f)
                lineTo(710f, 820f)
                close()
                moveTo(596f, 904.5f)
                quadTo(540f, 849f, 540f, 771f)
                quadTo(540f, 692f, 596f, 636f)
                quadTo(652f, 580f, 730f, 580f)
                quadTo(808f, 580f, 864f, 636f)
                quadTo(920f, 692f, 920f, 771f)
                quadTo(920f, 849f, 864f, 904.5f)
                quadTo(808f, 960f, 730f, 960f)
                quadTo(652f, 960f, 596f, 904.5f)
                close()
            }
        }.build()
        return _DeployedCodeAlert!!
    }

@Suppress("ObjectPropertyName")
private var _DeployedCodeAlert: ImageVector? = null
