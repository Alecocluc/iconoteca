package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.NoSound: ImageVector
    get() {
        if (_NoSound != null) {
            return _NoSound!!
        }
        _NoSound = ImageVector.Builder(
            name = "NoSound",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(724f, 523f)
                lineTo(632f, 616f)
                quadTo(623f, 625f, 611f, 625f)
                quadTo(599f, 625f, 590f, 616f)
                quadTo(581f, 607f, 581f, 594.5f)
                quadTo(581f, 582f, 590f, 573f)
                lineTo(682f, 481f)
                lineTo(589f, 389f)
                quadTo(580f, 380f, 580f, 368f)
                quadTo(580f, 356f, 589f, 347f)
                quadTo(598f, 338f, 610.5f, 338f)
                quadTo(623f, 338f, 632f, 347f)
                lineTo(724f, 439f)
                lineTo(816f, 346f)
                quadTo(825f, 337f, 837f, 337f)
                quadTo(849f, 337f, 858f, 346f)
                quadTo(867f, 355f, 867f, 367.5f)
                quadTo(867f, 380f, 858f, 389f)
                lineTo(766f, 481f)
                lineTo(859f, 573f)
                quadTo(868f, 582f, 868f, 594f)
                quadTo(868f, 606f, 859f, 615f)
                quadTo(850f, 624f, 837.5f, 624f)
                quadTo(825f, 624f, 816f, 615f)
                lineTo(724f, 523f)
                close()
                moveTo(280f, 600f)
                lineTo(150f, 600f)
                quadTo(137f, 600f, 128.5f, 591.5f)
                quadTo(120f, 583f, 120f, 570f)
                lineTo(120f, 390f)
                quadTo(120f, 377f, 128.5f, 368.5f)
                quadTo(137f, 360f, 150f, 360f)
                lineTo(280f, 360f)
                lineTo(429f, 211f)
                quadTo(443f, 197f, 461.5f, 204.5f)
                quadTo(480f, 212f, 480f, 232f)
                lineTo(480f, 728f)
                quadTo(480f, 748f, 461.5f, 755.5f)
                quadTo(443f, 763f, 429f, 749f)
                lineTo(280f, 600f)
                close()
                moveTo(420f, 312f)
                lineTo(307f, 420f)
                lineTo(180f, 420f)
                lineTo(180f, 540f)
                lineTo(307f, 540f)
                lineTo(420f, 649f)
                lineTo(420f, 312f)
                close()
                moveTo(311f, 479f)
                close()
            }
        }.build()
        return _NoSound!!
    }

@Suppress("ObjectPropertyName")
private var _NoSound: ImageVector? = null
