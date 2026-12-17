package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.ContrastCircle: ImageVector
    get() {
        if (_ContrastCircle != null) {
            return _ContrastCircle!!
        }
        _ContrastCircle = ImageVector.Builder(
            name = "ContrastCircle",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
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
                moveTo(479.81f, 820f)
                quadTo(622f, 820f, 721f, 721.19f)
                quadTo(820f, 622.37f, 820f, 480f)
                quadTo(820f, 412f, 794.5f, 350f)
                quadTo(769f, 288f, 721f, 240f)
                lineTo(240f, 720f)
                quadTo(287.75f, 767.87f, 349.83f, 793.94f)
                quadTo(411.9f, 820f, 479.81f, 820f)
                close()
                moveTo(489f, 641f)
                lineTo(489f, 591f)
                lineTo(685f, 591f)
                lineTo(685f, 641f)
                lineTo(489f, 641f)
                close()
                moveTo(324f, 460f)
                lineTo(374f, 460f)
                lineTo(374f, 373f)
                lineTo(462f, 373f)
                lineTo(462f, 323f)
                lineTo(374f, 323f)
                lineTo(374f, 236f)
                lineTo(324f, 236f)
                lineTo(324f, 323f)
                lineTo(237f, 323f)
                lineTo(237f, 373f)
                lineTo(324f, 373f)
                lineTo(324f, 460f)
                close()
            }
        }.build()
        return _ContrastCircle!!
    }

@Suppress("ObjectPropertyName")
private var _ContrastCircle: ImageVector? = null
