package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.MobileScreensaver: ImageVector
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
                moveTo(260f, 920f)
                quadTo(235.25f, 920f, 217.63f, 902.37f)
                quadTo(200f, 884.75f, 200f, 860f)
                lineTo(200f, 100f)
                quadTo(200f, 76f, 218f, 58f)
                quadTo(236f, 40f, 260f, 40f)
                lineTo(698f, 40f)
                quadTo(722.75f, 40f, 740.38f, 57.62f)
                quadTo(758f, 75.25f, 758f, 100f)
                lineTo(758f, 250f)
                quadTo(776f, 253f, 788f, 266.95f)
                quadTo(800f, 280.91f, 800f, 298.58f)
                lineTo(800f, 373f)
                quadTo(800f, 392f, 788f, 406f)
                quadTo(776f, 420f, 758f, 423f)
                lineTo(758f, 860f)
                quadTo(758f, 884.75f, 740.38f, 902.37f)
                quadTo(722.75f, 920f, 698f, 920f)
                lineTo(260f, 920f)
                close()
                moveTo(260f, 860f)
                lineTo(698f, 860f)
                lineTo(698f, 100f)
                lineTo(260f, 100f)
                lineTo(260f, 860f)
                close()
                moveTo(626f, 603f)
                quadTo(630.5f, 603f, 632.75f, 599f)
                quadTo(635f, 595f, 632f, 591f)
                lineTo(547f, 478f)
                quadTo(544.69f, 475f, 540.85f, 475f)
                quadTo(537f, 475f, 535f, 478f)
                lineTo(457f, 580f)
                lineTo(402f, 506f)
                quadTo(399.69f, 503f, 395.85f, 503f)
                quadTo(392f, 503f, 390f, 506f)
                lineTo(326f, 591f)
                quadTo(323f, 595f, 325.25f, 599f)
                quadTo(327.5f, 603f, 332f, 603f)
                lineTo(626f, 603f)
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
