package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Nature: ImageVector
    get() {
        if (_Nature != null) {
            return _Nature!!
        }
        _Nature = ImageVector.Builder(
            name = "Nature",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(230f, 880f)
                lineTo(230f, 820f)
                lineTo(450f, 820f)
                lineTo(450f, 640f)
                lineTo(360f, 640f)
                quadTo(277f, 640f, 218.5f, 581.5f)
                quadTo(160f, 523f, 160f, 440f)
                quadTo(160f, 380f, 193f, 329.5f)
                quadTo(226f, 279f, 282f, 256f)
                quadTo(291f, 181f, 347.5f, 130.5f)
                quadTo(404f, 80f, 480f, 80f)
                quadTo(556f, 80f, 612.5f, 130.5f)
                quadTo(669f, 181f, 678f, 256f)
                quadTo(734f, 279f, 767f, 329.5f)
                quadTo(800f, 380f, 800f, 440f)
                quadTo(800f, 523f, 741.5f, 581.5f)
                quadTo(683f, 640f, 600f, 640f)
                lineTo(510f, 640f)
                lineTo(510f, 820f)
                lineTo(740f, 820f)
                lineTo(740f, 880f)
                lineTo(230f, 880f)
                close()
            }
        }.build()
        return _Nature!!
    }

@Suppress("ObjectPropertyName")
private var _Nature: ImageVector? = null
