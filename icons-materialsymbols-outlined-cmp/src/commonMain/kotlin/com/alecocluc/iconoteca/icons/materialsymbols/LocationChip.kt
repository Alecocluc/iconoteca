package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.LocationChip: ImageVector
    get() {
        if (_LocationChip != null) {
            return _LocationChip!!
        }
        _LocationChip = ImageVector.Builder(
            name = "LocationChip",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 640f)
                quadTo(484f, 640f, 493f, 632f)
                lineTo(496f, 626f)
                quadTo(512f, 594f, 540f, 571f)
                quadTo(568f, 548f, 588f, 519f)
                quadTo(599f, 502f, 604.5f, 483.5f)
                quadTo(610f, 465f, 610f, 445f)
                quadTo(610f, 392f, 572f, 356f)
                quadTo(534f, 320f, 480f, 320f)
                quadTo(426f, 320f, 387.5f, 356f)
                quadTo(349f, 392f, 349f, 445f)
                quadTo(349f, 465f, 355f, 483.5f)
                quadTo(361f, 502f, 372f, 519f)
                quadTo(392f, 548f, 419.5f, 571f)
                quadTo(447f, 594f, 463f, 626f)
                lineTo(466f, 632f)
                quadTo(467f, 634f, 480f, 640f)
                close()
                moveTo(444.5f, 485.5f)
                quadTo(430f, 471f, 430f, 450f)
                quadTo(430f, 429f, 444.5f, 414.5f)
                quadTo(459f, 400f, 480f, 400f)
                quadTo(501f, 400f, 515.5f, 414.5f)
                quadTo(530f, 429f, 530f, 450f)
                quadTo(530f, 471f, 515.5f, 485.5f)
                quadTo(501f, 500f, 480f, 500f)
                quadTo(459f, 500f, 444.5f, 485.5f)
                close()
                moveTo(320f, 760f)
                quadTo(203f, 760f, 121.5f, 678.5f)
                quadTo(40f, 597f, 40f, 480f)
                quadTo(40f, 363f, 121.5f, 281.5f)
                quadTo(203f, 200f, 320f, 200f)
                lineTo(640f, 200f)
                quadTo(757f, 200f, 838.5f, 281.5f)
                quadTo(920f, 363f, 920f, 480f)
                quadTo(920f, 597f, 838.5f, 678.5f)
                quadTo(757f, 760f, 640f, 760f)
                lineTo(320f, 760f)
                close()
                moveTo(320f, 700f)
                lineTo(640f, 700f)
                quadTo(732f, 700f, 796f, 636f)
                quadTo(860f, 572f, 860f, 480f)
                quadTo(860f, 388f, 796f, 324f)
                quadTo(732f, 260f, 640f, 260f)
                lineTo(320f, 260f)
                quadTo(228f, 260f, 164f, 324f)
                quadTo(100f, 388f, 100f, 480f)
                quadTo(100f, 572f, 164f, 636f)
                quadTo(228f, 700f, 320f, 700f)
                close()
                moveTo(480f, 480f)
                close()
            }
        }.build()
        return _LocationChip!!
    }

@Suppress("ObjectPropertyName")
private var _LocationChip: ImageVector? = null
