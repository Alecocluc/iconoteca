package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.DualScreen: ImageVector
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
                moveTo(220f, 718f)
                lineTo(500f, 830f)
                lineTo(500f, 242f)
                lineTo(220f, 130f)
                lineTo(220f, 718f)
                close()
                moveTo(198f, 773f)
                quadTo(181f, 766f, 170.5f, 751.5f)
                quadTo(160f, 737f, 160f, 718f)
                lineTo(160f, 140f)
                quadTo(160f, 115.25f, 177.63f, 97.62f)
                quadTo(195.25f, 80f, 220f, 80f)
                lineTo(520f, 186f)
                quadTo(538f, 192f, 549f, 207.53f)
                quadTo(560f, 223.06f, 560f, 242f)
                lineTo(560f, 830f)
                quadTo(560f, 862.01f, 533.5f, 879.51f)
                quadTo(507f, 897f, 478f, 885f)
                lineTo(198f, 773f)
                close()
                moveTo(500f, 760f)
                lineTo(500f, 700f)
                lineTo(740f, 700f)
                lineTo(740f, 140f)
                lineTo(220f, 140f)
                lineTo(220f, 80f)
                lineTo(740f, 80f)
                quadTo(764.75f, 80f, 782.38f, 97.62f)
                quadTo(800f, 115.25f, 800f, 140f)
                lineTo(800f, 700f)
                quadTo(800f, 724.75f, 782.38f, 742.37f)
                quadTo(764.75f, 760f, 740f, 760f)
                lineTo(500f, 760f)
                close()
                moveTo(220f, 718f)
                lineTo(220f, 130f)
                lineTo(220f, 718f)
                close()
            }
        }.build()
        return _DualScreen!!
    }

@Suppress("ObjectPropertyName")
private var _DualScreen: ImageVector? = null
