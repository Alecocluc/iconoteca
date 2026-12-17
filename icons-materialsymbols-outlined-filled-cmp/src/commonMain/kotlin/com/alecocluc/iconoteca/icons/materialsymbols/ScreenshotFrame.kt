package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.ScreenshotFrame: ImageVector
    get() {
        if (_ScreenshotFrame != null) {
            return _ScreenshotFrame!!
        }
        _ScreenshotFrame = ImageVector.Builder(
            name = "ScreenshotFrame",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(200f, 270f)
                lineTo(200f, 140f)
                quadTo(200f, 116f, 218f, 98f)
                quadTo(236f, 80f, 260f, 80f)
                lineTo(390f, 80f)
                lineTo(390f, 140f)
                lineTo(260f, 140f)
                lineTo(260f, 270f)
                lineTo(200f, 270f)
                close()
                moveTo(260f, 880f)
                quadTo(236f, 880f, 218f, 862f)
                quadTo(200f, 844f, 200f, 820f)
                lineTo(200f, 690f)
                lineTo(260f, 690f)
                lineTo(260f, 820f)
                lineTo(390f, 820f)
                lineTo(390f, 880f)
                lineTo(260f, 880f)
                close()
                moveTo(700f, 270f)
                lineTo(700f, 140f)
                lineTo(570f, 140f)
                lineTo(570f, 80f)
                lineTo(700f, 80f)
                quadTo(724f, 80f, 742f, 98f)
                quadTo(760f, 116f, 760f, 140f)
                lineTo(760f, 270f)
                lineTo(700f, 270f)
                close()
                moveTo(570f, 880f)
                lineTo(570f, 820f)
                lineTo(700f, 820f)
                lineTo(700f, 690f)
                lineTo(760f, 690f)
                lineTo(760f, 820f)
                quadTo(760f, 844f, 742f, 862f)
                quadTo(724f, 880f, 700f, 880f)
                lineTo(570f, 880f)
                close()
            }
        }.build()
        return _ScreenshotFrame!!
    }

@Suppress("ObjectPropertyName")
private var _ScreenshotFrame: ImageVector? = null
