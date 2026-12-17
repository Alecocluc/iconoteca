package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.SlideLibrary: ImageVector
    get() {
        if (_SlideLibrary != null) {
            return _SlideLibrary!!
        }
        _SlideLibrary = ImageVector.Builder(
            name = "SlideLibrary",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 800f)
                lineTo(80f, 280f)
                lineTo(140f, 280f)
                lineTo(140f, 740f)
                lineTo(720f, 740f)
                lineTo(720f, 800f)
                lineTo(80f, 800f)
                close()
                moveTo(240f, 640f)
                lineTo(240f, 160f)
                lineTo(658f, 160f)
                lineTo(598f, 220f)
                lineTo(300f, 220f)
                lineTo(300f, 580f)
                lineTo(820f, 580f)
                lineTo(820f, 282f)
                lineTo(880f, 222f)
                lineTo(880f, 640f)
                lineTo(240f, 640f)
                close()
                moveTo(540f, 471f)
                quadTo(519f, 471f, 501f, 462f)
                quadTo(483f, 453f, 470f, 436f)
                quadTo(484f, 436f, 494.5f, 425.5f)
                quadTo(505f, 415f, 505f, 401f)
                quadTo(505f, 379f, 520.5f, 364f)
                quadTo(536f, 349f, 558f, 349f)
                quadTo(580f, 349f, 595f, 364f)
                quadTo(610f, 379f, 610f, 401f)
                quadTo(610f, 430f, 589.5f, 450.5f)
                quadTo(569f, 471f, 540f, 471f)
                close()
                moveTo(659f, 357f)
                lineTo(602f, 300f)
                lineTo(788f, 116f)
                lineTo(844f, 172f)
                lineTo(659f, 357f)
                close()
            }
        }.build()
        return _SlideLibrary!!
    }

@Suppress("ObjectPropertyName")
private var _SlideLibrary: ImageVector? = null
