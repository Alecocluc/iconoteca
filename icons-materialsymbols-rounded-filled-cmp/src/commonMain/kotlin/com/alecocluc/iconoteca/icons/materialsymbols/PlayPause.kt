package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.PlayPause: ImageVector
    get() {
        if (_PlayPause != null) {
            return _PlayPause!!
        }
        _PlayPause = ImageVector.Builder(
            name = "PlayPause",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(247f, 597f)
                quadTo(232f, 607f, 216f, 598.44f)
                quadTo(200f, 589.87f, 200f, 572f)
                lineTo(200f, 388f)
                quadTo(200f, 370.13f, 216f, 361.56f)
                quadTo(232f, 353f, 247f, 363f)
                lineTo(383f, 455f)
                quadTo(397f, 464.11f, 397f, 480.06f)
                quadTo(397f, 496f, 383f, 505f)
                lineTo(247f, 597f)
                close()
                moveTo(548.5f, 631.37f)
                quadTo(540f, 622.75f, 540f, 610f)
                lineTo(540f, 350f)
                quadTo(540f, 337.25f, 548.68f, 328.62f)
                quadTo(557.35f, 320f, 570.18f, 320f)
                quadTo(583f, 320f, 591.5f, 328.62f)
                quadTo(600f, 337.25f, 600f, 350f)
                lineTo(600f, 610f)
                quadTo(600f, 622.75f, 591.32f, 631.37f)
                quadTo(582.65f, 640f, 569.82f, 640f)
                quadTo(557f, 640f, 548.5f, 631.37f)
                close()
                moveTo(708.5f, 631.37f)
                quadTo(700f, 622.75f, 700f, 610f)
                lineTo(700f, 350f)
                quadTo(700f, 337.25f, 708.68f, 328.62f)
                quadTo(717.35f, 320f, 730.18f, 320f)
                quadTo(743f, 320f, 751.5f, 328.62f)
                quadTo(760f, 337.25f, 760f, 350f)
                lineTo(760f, 610f)
                quadTo(760f, 622.75f, 751.32f, 631.37f)
                quadTo(742.65f, 640f, 729.82f, 640f)
                quadTo(717f, 640f, 708.5f, 631.37f)
                close()
            }
        }.build()
        return _PlayPause!!
    }

@Suppress("ObjectPropertyName")
private var _PlayPause: ImageVector? = null
