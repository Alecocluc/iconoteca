package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.MobileScreensaver: ImageVector
    get() {
        if (_MobileScreensaver != null) {
            return _MobileScreensaver!!
        }
        _MobileScreensaver = ImageVector.Builder(
            name = "MobileScreensaver",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(200f, 920f)
                lineTo(200f, 40f)
                lineTo(758f, 40f)
                lineTo(758f, 250f)
                lineTo(800f, 250f)
                lineTo(800f, 423f)
                lineTo(758f, 423f)
                lineTo(758f, 920f)
                lineTo(200f, 920f)
                close()
                moveTo(260f, 860f)
                lineTo(698f, 860f)
                lineTo(698f, 100f)
                lineTo(260f, 100f)
                lineTo(260f, 860f)
                close()
                moveTo(317f, 603f)
                lineTo(641f, 603f)
                lineTo(541f, 470f)
                lineTo(457f, 580f)
                lineTo(396f, 498f)
                lineTo(317f, 603f)
                close()
                moveTo(632f, 392f)
                quadTo(641f, 383f, 641f, 371f)
                quadTo(641f, 359f, 632f, 350f)
                quadTo(623f, 341f, 611f, 341f)
                quadTo(599f, 341f, 590f, 350f)
                quadTo(581f, 359f, 581f, 371f)
                quadTo(581f, 383f, 590f, 392f)
                quadTo(599f, 401f, 611f, 401f)
                quadTo(623f, 401f, 632f, 392f)
                close()
                moveTo(260f, 860f)
                lineTo(260f, 100f)
                lineTo(260f, 860f)
                close()
            }
        }.build()
        return _MobileScreensaver!!
    }

@Suppress("ObjectPropertyName")
private var _MobileScreensaver: ImageVector? = null
