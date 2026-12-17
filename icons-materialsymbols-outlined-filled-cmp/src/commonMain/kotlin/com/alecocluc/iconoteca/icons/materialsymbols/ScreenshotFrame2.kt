package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.ScreenshotFrame2: ImageVector
    get() {
        if (_ScreenshotFrame2 != null) {
            return _ScreenshotFrame2!!
        }
        _ScreenshotFrame2 = ImageVector.Builder(
            name = "ScreenshotFrame2",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(820f, 390f)
                lineTo(820f, 260f)
                lineTo(690f, 260f)
                lineTo(690f, 200f)
                lineTo(820f, 200f)
                quadTo(844f, 200f, 862f, 218f)
                quadTo(880f, 236f, 880f, 260f)
                lineTo(880f, 390f)
                lineTo(820f, 390f)
                close()
                moveTo(80f, 390f)
                lineTo(80f, 260f)
                quadTo(80f, 236f, 98f, 218f)
                quadTo(116f, 200f, 140f, 200f)
                lineTo(270f, 200f)
                lineTo(270f, 260f)
                lineTo(140f, 260f)
                lineTo(140f, 390f)
                lineTo(80f, 390f)
                close()
                moveTo(690f, 760f)
                lineTo(690f, 700f)
                lineTo(820f, 700f)
                lineTo(820f, 570f)
                lineTo(880f, 570f)
                lineTo(880f, 700f)
                quadTo(880f, 724f, 862f, 742f)
                quadTo(844f, 760f, 820f, 760f)
                lineTo(690f, 760f)
                close()
                moveTo(140f, 760f)
                quadTo(116f, 760f, 98f, 742f)
                quadTo(80f, 724f, 80f, 700f)
                lineTo(80f, 570f)
                lineTo(140f, 570f)
                lineTo(140f, 700f)
                lineTo(270f, 700f)
                lineTo(270f, 760f)
                lineTo(140f, 760f)
                close()
            }
        }.build()
        return _ScreenshotFrame2!!
    }

@Suppress("ObjectPropertyName")
private var _ScreenshotFrame2: ImageVector? = null
