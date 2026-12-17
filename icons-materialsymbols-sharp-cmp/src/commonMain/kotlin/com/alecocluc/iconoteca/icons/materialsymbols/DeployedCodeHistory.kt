package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.DeployedCodeHistory: ImageVector
    get() {
        if (_DeployedCodeHistory != null) {
            return _DeployedCodeHistory!!
        }
        _DeployedCodeHistory = ImageVector.Builder(
            name = "DeployedCodeHistory",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(751f, 766f)
                lineTo(751f, 642f)
                lineTo(709f, 642f)
                lineTo(709f, 777.78f)
                lineTo(808f, 869f)
                lineTo(835f, 842f)
                lineTo(751f, 766f)
                close()
                moveTo(480f, 446f)
                lineTo(746f, 291f)
                lineTo(480f, 137f)
                lineTo(213f, 291f)
                lineTo(480f, 446f)
                close()
                moveTo(120f, 685f)
                lineTo(120f, 275f)
                lineTo(480f, 68f)
                lineTo(840f, 275f)
                lineTo(840f, 520f)
                lineTo(780f, 520f)
                lineTo(780f, 340f)
                lineTo(481f, 515f)
                lineTo(180f, 341f)
                lineTo(180f, 650f)
                lineTo(487f, 827f)
                lineTo(487f, 896f)
                lineTo(120f, 685f)
                close()
                moveTo(596f, 904.6f)
                quadTo(540f, 849.2f, 540f, 770.6f)
                quadTo(540f, 692f, 596f, 636f)
                quadTo(652f, 580f, 730f, 580f)
                quadTo(808f, 580f, 864f, 635.87f)
                quadTo(920f, 691.73f, 920f, 771f)
                quadTo(920f, 849.43f, 864f, 904.72f)
                quadTo(808f, 960f, 730f, 960f)
                quadTo(652f, 960f, 596f, 904.6f)
                close()
                moveTo(487f, 482f)
                close()
            }
        }.build()
        return _DeployedCodeHistory!!
    }

@Suppress("ObjectPropertyName")
private var _DeployedCodeHistory: ImageVector? = null
