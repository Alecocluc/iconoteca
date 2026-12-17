package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Loupe: ImageVector
    get() {
        if (_Loupe != null) {
            return _Loupe!!
        }
        _Loupe = ImageVector.Builder(
            name = "Loupe",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(450f, 682f)
                lineTo(510f, 682f)
                lineTo(510f, 514f)
                lineTo(678f, 514f)
                lineTo(678f, 454f)
                lineTo(510f, 454f)
                lineTo(510f, 286f)
                lineTo(450f, 286f)
                lineTo(450f, 454f)
                lineTo(282f, 454f)
                lineTo(282f, 514f)
                lineTo(450f, 514f)
                lineTo(450f, 682f)
                close()
                moveTo(479.59f, 880f)
                quadTo(397f, 880f, 324f, 848.5f)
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
                lineTo(880f, 798f)
                quadTo(880f, 831.82f, 855.91f, 855.91f)
                quadTo(831.83f, 880f, 798f, 880f)
                lineTo(479.59f, 880f)
                close()
                moveTo(480f, 820f)
                quadTo(622.38f, 820f, 721.19f, 721.19f)
                quadTo(820f, 622.37f, 820f, 480f)
                quadTo(820f, 337.62f, 721.19f, 238.81f)
                quadTo(622.38f, 140f, 480f, 140f)
                quadTo(337.63f, 140f, 238.81f, 238.81f)
                quadTo(140f, 337.62f, 140f, 480f)
                quadTo(140f, 622.37f, 238.81f, 721.19f)
                quadTo(337.63f, 820f, 480f, 820f)
                close()
                moveTo(480f, 484f)
                close()
            }
        }.build()
        return _Loupe!!
    }

@Suppress("ObjectPropertyName")
private var _Loupe: ImageVector? = null
