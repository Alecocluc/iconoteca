package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.MobileScreensaver: ImageVector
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
                quadTo(235f, 920f, 217.5f, 902.5f)
                quadTo(200f, 885f, 200f, 860f)
                lineTo(200f, 100f)
                quadTo(200f, 76f, 218f, 58f)
                quadTo(236f, 40f, 260f, 40f)
                lineTo(698f, 40f)
                quadTo(723f, 40f, 740.5f, 57.5f)
                quadTo(758f, 75f, 758f, 100f)
                lineTo(758f, 250f)
                quadTo(776f, 253f, 788f, 267f)
                quadTo(800f, 281f, 800f, 299f)
                lineTo(800f, 373f)
                quadTo(800f, 392f, 788f, 406f)
                quadTo(776f, 420f, 758f, 423f)
                lineTo(758f, 860f)
                quadTo(758f, 885f, 740.5f, 902.5f)
                quadTo(723f, 920f, 698f, 920f)
                lineTo(260f, 920f)
                close()
                moveTo(626f, 603f)
                quadTo(631f, 603f, 633f, 599f)
                quadTo(635f, 595f, 632f, 591f)
                lineTo(547f, 478f)
                quadTo(545f, 475f, 541f, 475f)
                quadTo(537f, 475f, 535f, 478f)
                lineTo(457f, 580f)
                lineTo(402f, 506f)
                quadTo(400f, 503f, 396f, 503f)
                quadTo(392f, 503f, 390f, 506f)
                lineTo(326f, 591f)
                quadTo(323f, 595f, 325f, 599f)
                quadTo(327f, 603f, 332f, 603f)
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
            }
        }.build()
        return _MobileScreensaver!!
    }

@Suppress("ObjectPropertyName")
private var _MobileScreensaver: ImageVector? = null
