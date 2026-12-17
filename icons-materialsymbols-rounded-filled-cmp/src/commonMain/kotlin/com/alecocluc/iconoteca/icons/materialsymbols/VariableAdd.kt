package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.VariableAdd: ImageVector
    get() {
        if (_VariableAdd != null) {
            return _VariableAdd!!
        }
        _VariableAdd = ImageVector.Builder(
            name = "VariableAdd",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(150f, 680f)
                quadTo(137.25f, 680f, 128.63f, 671.37f)
                quadTo(120f, 662.75f, 120f, 650f)
                lineTo(120f, 310f)
                quadTo(120f, 297.25f, 128.63f, 288.62f)
                quadTo(137.25f, 280f, 150f, 280f)
                lineTo(810f, 280f)
                quadTo(822.75f, 280f, 831.38f, 288.62f)
                quadTo(840f, 297.25f, 840f, 310f)
                lineTo(840f, 416f)
                quadTo(840f, 427f, 832.5f, 434f)
                quadTo(825f, 441f, 814f, 440f)
                quadTo(770f, 439f, 731.5f, 455f)
                quadTo(693f, 471f, 662f, 502f)
                quadTo(631f, 533f, 615f, 571.74f)
                quadTo(599f, 610.47f, 600f, 654f)
                quadTo(600f, 665f, 593.5f, 672.5f)
                quadTo(587f, 680f, 576f, 680f)
                lineTo(150f, 680f)
                close()
                moveTo(780f, 680f)
                lineTo(690f, 680f)
                quadTo(677.25f, 680f, 668.63f, 671.32f)
                quadTo(660f, 662.65f, 660f, 649.82f)
                quadTo(660f, 637f, 668.63f, 628.5f)
                quadTo(677.25f, 620f, 690f, 620f)
                lineTo(780f, 620f)
                lineTo(780f, 530f)
                quadTo(780f, 517.25f, 788.68f, 508.62f)
                quadTo(797.35f, 500f, 810.18f, 500f)
                quadTo(823f, 500f, 831.5f, 508.62f)
                quadTo(840f, 517.25f, 840f, 530f)
                lineTo(840f, 620f)
                lineTo(930f, 620f)
                quadTo(942.75f, 620f, 951.38f, 628.68f)
                quadTo(960f, 637.35f, 960f, 650.18f)
                quadTo(960f, 663f, 951.38f, 671.5f)
                quadTo(942.75f, 680f, 930f, 680f)
                lineTo(840f, 680f)
                lineTo(840f, 770f)
                quadTo(840f, 782.75f, 831.32f, 791.37f)
                quadTo(822.65f, 800f, 809.82f, 800f)
                quadTo(797f, 800f, 788.5f, 791.37f)
                quadTo(780f, 782.75f, 780f, 770f)
                lineTo(780f, 680f)
                close()
            }
        }.build()
        return _VariableAdd!!
    }

@Suppress("ObjectPropertyName")
private var _VariableAdd: ImageVector? = null
