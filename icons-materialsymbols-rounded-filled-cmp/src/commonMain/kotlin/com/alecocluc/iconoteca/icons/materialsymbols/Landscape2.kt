package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Landscape2: ImageVector
    get() {
        if (_Landscape2 != null) {
            return _Landscape2!!
        }
        _Landscape2 = ImageVector.Builder(
            name = "Landscape2",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(95f, 800f)
                quadTo(78f, 800f, 69f, 785.5f)
                quadTo(60f, 771f, 68f, 756f)
                lineTo(191f, 511f)
                quadTo(199f, 496f, 213.5f, 487f)
                quadTo(228f, 478f, 245f, 478f)
                quadTo(263f, 478f, 277.5f, 488f)
                quadTo(292f, 498f, 300f, 515f)
                lineTo(337f, 603f)
                quadTo(343f, 616f, 358.5f, 615f)
                quadTo(374f, 614f, 378f, 601f)
                lineTo(467f, 303f)
                quadTo(481f, 258f, 519f, 230f)
                quadTo(557f, 202f, 604f, 202f)
                quadTo(651f, 202f, 688.5f, 229f)
                quadTo(726f, 256f, 741f, 301f)
                lineTo(901f, 760f)
                quadTo(906f, 774f, 897.5f, 787f)
                quadTo(889f, 800f, 873f, 800f)
                lineTo(95f, 800f)
                close()
                moveTo(229f, 386f)
                quadTo(182f, 386f, 149f, 353f)
                quadTo(116f, 320f, 116f, 273f)
                quadTo(116f, 227f, 149f, 193.5f)
                quadTo(182f, 160f, 229f, 160f)
                quadTo(275f, 160f, 308.5f, 193.5f)
                quadTo(342f, 227f, 342f, 273f)
                quadTo(342f, 320f, 308.5f, 353f)
                quadTo(275f, 386f, 229f, 386f)
                close()
            }
        }.build()
        return _Landscape2!!
    }

@Suppress("ObjectPropertyName")
private var _Landscape2: ImageVector? = null
