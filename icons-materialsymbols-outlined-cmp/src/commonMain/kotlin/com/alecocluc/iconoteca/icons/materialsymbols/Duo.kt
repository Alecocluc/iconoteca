package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Duo: ImageVector
    get() {
        if (_Duo != null) {
            return _Duo!!
        }
        _Duo = ImageVector.Builder(
            name = "Duo",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 880f)
                quadTo(397f, 880f, 324f, 848.5f)
                quadTo(251f, 817f, 197f, 763f)
                quadTo(143f, 709f, 111.5f, 636f)
                quadTo(80f, 563f, 80f, 480f)
                quadTo(80f, 397f, 111.5f, 324f)
                quadTo(143f, 251f, 197f, 197f)
                quadTo(251f, 143f, 324f, 111.5f)
                quadTo(397f, 80f, 480f, 80f)
                lineTo(820f, 80f)
                quadTo(843f, 80f, 861.5f, 98.5f)
                quadTo(880f, 117f, 880f, 140f)
                lineTo(880f, 480f)
                quadTo(880f, 563f, 848.5f, 636f)
                quadTo(817f, 709f, 763f, 763f)
                quadTo(709f, 817f, 636f, 848.5f)
                quadTo(563f, 880f, 480f, 880f)
                close()
                moveTo(480f, 820f)
                quadTo(622.38f, 820f, 721.19f, 721.19f)
                quadTo(820f, 622.37f, 820f, 480f)
                lineTo(820f, 140f)
                lineTo(480f, 140f)
                quadTo(337.63f, 140f, 238.81f, 238.81f)
                quadTo(140f, 337.62f, 140f, 480f)
                quadTo(140f, 622.37f, 238.81f, 721.19f)
                quadTo(337.63f, 820f, 480f, 820f)
                close()
                moveTo(284f, 598f)
                lineTo(558f, 598f)
                lineTo(558f, 511f)
                lineTo(684f, 598f)
                lineTo(684f, 364f)
                lineTo(558f, 451f)
                lineTo(558f, 364f)
                lineTo(284f, 364f)
                lineTo(284f, 598f)
                close()
                moveTo(480f, 480f)
                close()
            }
        }.build()
        return _Duo!!
    }

@Suppress("ObjectPropertyName")
private var _Duo: ImageVector? = null
