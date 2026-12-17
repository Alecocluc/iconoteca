package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.SquareCircle: ImageVector
    get() {
        if (_SquareCircle != null) {
            return _SquareCircle!!
        }
        _SquareCircle = ImageVector.Builder(
            name = "SquareCircle",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(336f, 654f)
                lineTo(624f, 654f)
                quadTo(636.75f, 654f, 645.38f, 645.37f)
                quadTo(654f, 636.75f, 654f, 624f)
                lineTo(654f, 336f)
                quadTo(654f, 323.25f, 645.38f, 314.62f)
                quadTo(636.75f, 306f, 624f, 306f)
                lineTo(336f, 306f)
                quadTo(323.25f, 306f, 314.63f, 314.62f)
                quadTo(306f, 323.25f, 306f, 336f)
                lineTo(306f, 624f)
                quadTo(306f, 636.75f, 314.63f, 645.37f)
                quadTo(323.25f, 654f, 336f, 654f)
                close()
                moveTo(366f, 594f)
                lineTo(366f, 366f)
                lineTo(594f, 366f)
                lineTo(594f, 594f)
                lineTo(366f, 594f)
                close()
                moveTo(324f, 848.5f)
                quadTo(251f, 817f, 197f, 763f)
                quadTo(143f, 709f, 111.5f, 636f)
                quadTo(80f, 563f, 80f, 480f)
                quadTo(80f, 397f, 111.5f, 324f)
                quadTo(143f, 251f, 197f, 197f)
                quadTo(251f, 143f, 324f, 111.5f)
                quadTo(397f, 80f, 480f, 80f)
                quadTo(563f, 80f, 636f, 111.5f)
                quadTo(709f, 143f, 763f, 197f)
                quadTo(817f, 251f, 848.5f, 324f)
                quadTo(880f, 397f, 880f, 480f)
                quadTo(880f, 563f, 848.5f, 636f)
                quadTo(817f, 709f, 763f, 763f)
                quadTo(709f, 817f, 636f, 848.5f)
                quadTo(563f, 880f, 480f, 880f)
                quadTo(397f, 880f, 324f, 848.5f)
                close()
                moveTo(479.51f, 820f)
                quadTo(621.03f, 820f, 720.51f, 721f)
                quadTo(820f, 622f, 820f, 480.49f)
                quadTo(820f, 338.97f, 720.51f, 239.49f)
                quadTo(621.03f, 140f, 479.51f, 140f)
                quadTo(338f, 140f, 239f, 239.49f)
                quadTo(140f, 338.97f, 140f, 480.49f)
                quadTo(140f, 622f, 239f, 721f)
                quadTo(338f, 820f, 479.51f, 820f)
                close()
                moveTo(480f, 480f)
                close()
            }
        }.build()
        return _SquareCircle!!
    }

@Suppress("ObjectPropertyName")
private var _SquareCircle: ImageVector? = null
