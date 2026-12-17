package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.ScreenshotRegion: ImageVector
    get() {
        if (_ScreenshotRegion != null) {
            return _ScreenshotRegion!!
        }
        _ScreenshotRegion = ImageVector.Builder(
            name = "ScreenshotRegion",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(700f, 900f)
                lineTo(700f, 760f)
                lineTo(560f, 760f)
                lineTo(560f, 700f)
                lineTo(700f, 700f)
                lineTo(700f, 560f)
                lineTo(760f, 560f)
                lineTo(760f, 700f)
                lineTo(900f, 700f)
                lineTo(900f, 760f)
                lineTo(760f, 760f)
                lineTo(760f, 900f)
                lineTo(700f, 900f)
                close()
                moveTo(200f, 760f)
                lineTo(200f, 560f)
                lineTo(260f, 560f)
                lineTo(260f, 700f)
                lineTo(400f, 700f)
                lineTo(400f, 760f)
                lineTo(200f, 760f)
                close()
                moveTo(200f, 400f)
                lineTo(200f, 200f)
                lineTo(400f, 200f)
                lineTo(400f, 260f)
                lineTo(260f, 260f)
                lineTo(260f, 400f)
                lineTo(200f, 400f)
                close()
                moveTo(700f, 400f)
                lineTo(700f, 260f)
                lineTo(560f, 260f)
                lineTo(560f, 200f)
                lineTo(760f, 200f)
                lineTo(760f, 400f)
                lineTo(700f, 400f)
                close()
            }
        }.build()
        return _ScreenshotRegion!!
    }

@Suppress("ObjectPropertyName")
private var _ScreenshotRegion: ImageVector? = null
