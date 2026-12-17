package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.ScreenshotKeyboard: ImageVector
    get() {
        if (_ScreenshotKeyboard != null) {
            return _ScreenshotKeyboard!!
        }
        _ScreenshotKeyboard = ImageVector.Builder(
            name = "ScreenshotKeyboard",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 480f)
                close()
                moveTo(586.5f, 586.5f)
                quadTo(630f, 543f, 630f, 480f)
                quadTo(630f, 417f, 586.5f, 373.5f)
                quadTo(543f, 330f, 480f, 330f)
                quadTo(417f, 330f, 373.5f, 373.5f)
                quadTo(330f, 417f, 330f, 480f)
                quadTo(330f, 543f, 373.5f, 586.5f)
                quadTo(417f, 630f, 480f, 630f)
                quadTo(543f, 630f, 586.5f, 586.5f)
                close()
                moveTo(80f, 800f)
                lineTo(80f, 160f)
                lineTo(880f, 160f)
                lineTo(880f, 800f)
                lineTo(80f, 800f)
                close()
            }
        }.build()
        return _ScreenshotKeyboard!!
    }

@Suppress("ObjectPropertyName")
private var _ScreenshotKeyboard: ImageVector? = null
