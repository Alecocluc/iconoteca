package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Album: ImageVector
    get() {
        if (_Album != null) {
            return _Album!!
        }
        _Album = ImageVector.Builder(
            name = "Album",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 644f)
                quadTo(550f, 644f, 600f, 596.5f)
                quadTo(650f, 549f, 650f, 480f)
                quadTo(650f, 409f, 600.5f, 359.5f)
                quadTo(551f, 310f, 480f, 310f)
                quadTo(411f, 310f, 363.5f, 360f)
                quadTo(316f, 410f, 316f, 480f)
                quadTo(316f, 549f, 363.5f, 596.5f)
                quadTo(411f, 644f, 480f, 644f)
                close()
                moveTo(451.5f, 508.5f)
                quadTo(440f, 497f, 440f, 480f)
                quadTo(440f, 463f, 451.5f, 451.5f)
                quadTo(463f, 440f, 480f, 440f)
                quadTo(497f, 440f, 508.5f, 451.5f)
                quadTo(520f, 463f, 520f, 480f)
                quadTo(520f, 497f, 508.5f, 508.5f)
                quadTo(497f, 520f, 480f, 520f)
                quadTo(463f, 520f, 451.5f, 508.5f)
                close()
                moveTo(480f, 880f)
                quadTo(398f, 880f, 325f, 848.5f)
                quadTo(252f, 817f, 197.5f, 762.5f)
                quadTo(143f, 708f, 111.5f, 635f)
                quadTo(80f, 562f, 80f, 480f)
                quadTo(80f, 397f, 111.5f, 324f)
                quadTo(143f, 251f, 197.5f, 197f)
                quadTo(252f, 143f, 325f, 111.5f)
                quadTo(398f, 80f, 480f, 80f)
                quadTo(563f, 80f, 636f, 111.5f)
                quadTo(709f, 143f, 763f, 197f)
                quadTo(817f, 251f, 848.5f, 324f)
                quadTo(880f, 397f, 880f, 480f)
                quadTo(880f, 562f, 848.5f, 635f)
                quadTo(817f, 708f, 763f, 762.5f)
                quadTo(709f, 817f, 636f, 848.5f)
                quadTo(563f, 880f, 480f, 880f)
                close()
                moveTo(480f, 820f)
                quadTo(622f, 820f, 721f, 720.5f)
                quadTo(820f, 621f, 820f, 480f)
                quadTo(820f, 338f, 721f, 239f)
                quadTo(622f, 140f, 480f, 140f)
                quadTo(339f, 140f, 239.5f, 239f)
                quadTo(140f, 338f, 140f, 480f)
                quadTo(140f, 621f, 239.5f, 720.5f)
                quadTo(339f, 820f, 480f, 820f)
                close()
                moveTo(480f, 480f)
                close()
            }
        }.build()
        return _Album!!
    }

@Suppress("ObjectPropertyName")
private var _Album: ImageVector? = null
