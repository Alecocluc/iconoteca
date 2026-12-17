package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.DualScreen: ImageVector
    get() {
        if (_DualScreen != null) {
            return _DualScreen!!
        }
        _DualScreen = ImageVector.Builder(
            name = "DualScreen",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(198f, 773f)
                quadTo(181f, 766f, 170.5f, 751f)
                quadTo(160f, 736f, 160f, 718f)
                lineTo(160f, 140f)
                quadTo(160f, 108f, 186.5f, 91f)
                quadTo(213f, 74f, 244f, 85f)
                lineTo(520f, 186f)
                quadTo(538f, 193f, 549f, 208f)
                quadTo(560f, 223f, 560f, 242f)
                lineTo(560f, 830f)
                quadTo(560f, 862f, 533.5f, 879.5f)
                quadTo(507f, 897f, 478f, 885f)
                lineTo(198f, 773f)
                close()
                moveTo(620f, 760f)
                lineTo(620f, 242f)
                quadTo(620f, 169f, 551f, 138f)
                quadTo(482f, 107f, 410f, 80f)
                lineTo(740f, 80f)
                quadTo(765f, 80f, 782.5f, 97.5f)
                quadTo(800f, 115f, 800f, 140f)
                lineTo(800f, 700f)
                quadTo(800f, 725f, 782.5f, 742.5f)
                quadTo(765f, 760f, 740f, 760f)
                lineTo(620f, 760f)
                close()
            }
        }.build()
        return _DualScreen!!
    }

@Suppress("ObjectPropertyName")
private var _DualScreen: ImageVector? = null
