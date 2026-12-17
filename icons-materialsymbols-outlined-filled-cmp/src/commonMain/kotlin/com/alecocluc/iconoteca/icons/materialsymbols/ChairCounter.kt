package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.ChairCounter: ImageVector
    get() {
        if (_ChairCounter != null) {
            return _ChairCounter!!
        }
        _ChairCounter = ImageVector.Builder(
            name = "ChairCounter",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(283f, 880f)
                lineTo(283f, 837f)
                quadTo(321f, 810f, 362.5f, 796.5f)
                quadTo(404f, 783f, 450f, 780f)
                lineTo(450f, 675f)
                lineTo(325f, 675f)
                lineTo(325f, 615f)
                lineTo(450f, 615f)
                lineTo(450f, 346f)
                lineTo(376f, 346f)
                quadTo(355f, 346f, 343.5f, 334f)
                quadTo(332f, 322f, 325f, 304f)
                lineTo(230f, 304f)
                quadTo(202f, 304f, 181f, 285.5f)
                quadTo(160f, 267f, 160f, 238f)
                quadTo(160f, 172f, 203.5f, 126f)
                quadTo(247f, 80f, 313f, 80f)
                lineTo(646f, 80f)
                quadTo(712f, 80f, 756f, 126f)
                quadTo(800f, 172f, 800f, 238f)
                quadTo(800f, 267f, 779f, 285.5f)
                quadTo(758f, 304f, 729f, 304f)
                lineTo(634f, 304f)
                quadTo(627f, 321f, 616f, 333.5f)
                quadTo(605f, 346f, 584f, 346f)
                lineTo(510f, 346f)
                lineTo(510f, 615f)
                lineTo(634f, 615f)
                lineTo(634f, 675f)
                lineTo(510f, 675f)
                lineTo(510f, 780f)
                quadTo(555f, 783f, 597f, 796.5f)
                quadTo(639f, 810f, 676f, 837f)
                lineTo(676f, 880f)
                lineTo(283f, 880f)
                close()
            }
        }.build()
        return _ChairCounter!!
    }

@Suppress("ObjectPropertyName")
private var _ChairCounter: ImageVector? = null
