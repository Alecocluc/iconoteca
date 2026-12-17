package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.ScreenshotFrame: ImageVector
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
                lineTo(200f, 80f)
                lineTo(390f, 80f)
                lineTo(390f, 140f)
                lineTo(260f, 140f)
                lineTo(260f, 270f)
                lineTo(200f, 270f)
                close()
                moveTo(200f, 880f)
                lineTo(200f, 690f)
                lineTo(260f, 690f)
                lineTo(260f, 820f)
                lineTo(390f, 820f)
                lineTo(390f, 880f)
                lineTo(200f, 880f)
                close()
                moveTo(700f, 270f)
                lineTo(700f, 140f)
                lineTo(570f, 140f)
                lineTo(570f, 80f)
                lineTo(760f, 80f)
                lineTo(760f, 270f)
                lineTo(700f, 270f)
                close()
                moveTo(570f, 880f)
                lineTo(570f, 820f)
                lineTo(700f, 820f)
                lineTo(700f, 690f)
                lineTo(760f, 690f)
                lineTo(760f, 880f)
                lineTo(570f, 880f)
                close()
            }
        }.build()
        return _ScreenshotFrame!!
    }

@Suppress("ObjectPropertyName")
private var _ScreenshotFrame: ImageVector? = null
