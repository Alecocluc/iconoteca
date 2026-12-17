package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.ChessKnight: ImageVector
    get() {
        if (_ChessKnight != null) {
            return _ChessKnight!!
        }
        _ChessKnight = ImageVector.Builder(
            name = "ChessKnight",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(201f, 881f)
                lineTo(201f, 720f)
                quadTo(201f, 702.83f, 210f, 689.02f)
                quadTo(219f, 675.21f, 234f, 667f)
                lineTo(451f, 559f)
                lineTo(451f, 462f)
                lineTo(290f, 541f)
                quadTo(279f, 546f, 266.84f, 549f)
                quadTo(254.67f, 552f, 242.51f, 552f)
                quadTo(213.5f, 552f, 187.77f, 536.93f)
                quadTo(162.04f, 521.86f, 148f, 494f)
                quadTo(135f, 468f, 136.5f, 440f)
                quadTo(138f, 412f, 154f, 389f)
                lineTo(287f, 192f)
                lineTo(211f, 79f)
                lineTo(440f, 79f)
                quadTo(574f, 79f, 667.5f, 172f)
                quadTo(761f, 265f, 761f, 398f)
                lineTo(761f, 881f)
                lineTo(201f, 881f)
                close()
                moveTo(262f, 821f)
                lineTo(701f, 821f)
                lineTo(701f, 398f)
                quadTo(701f, 290.08f, 624.88f, 214.54f)
                quadTo(548.75f, 139f, 440f, 139f)
                lineTo(324f, 139f)
                lineTo(360f, 192f)
                lineTo(205f, 422f)
                quadTo(198.33f, 432.88f, 197.67f, 444.44f)
                quadTo(197f, 456f, 202f, 467f)
                quadTo(209f, 481f, 220.56f, 486.5f)
                quadTo(232.12f, 492f, 243f, 492f)
                quadTo(246f, 492f, 263f, 488f)
                lineTo(512f, 365f)
                lineTo(512f, 597f)
                lineTo(262f, 720f)
                lineTo(262f, 821f)
                close()
                moveTo(451f, 462f)
                close()
            }
        }.build()
        return _ChessKnight!!
    }

@Suppress("ObjectPropertyName")
private var _ChessKnight: ImageVector? = null
