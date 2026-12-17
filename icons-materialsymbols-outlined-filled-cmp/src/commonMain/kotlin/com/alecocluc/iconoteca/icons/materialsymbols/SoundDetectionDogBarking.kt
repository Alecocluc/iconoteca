package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.SoundDetectionDogBarking: ImageVector
    get() {
        if (_SoundDetectionDogBarking != null) {
            return _SoundDetectionDogBarking!!
        }
        _SoundDetectionDogBarking = ImageVector.Builder(
            name = "SoundDetectionDogBarking",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(194f, 880f)
                lineTo(194f, 563f)
                lineTo(383f, 752f)
                quadTo(425f, 706f, 457.5f, 653f)
                quadTo(490f, 600f, 490f, 537f)
                quadTo(490f, 487f, 470.5f, 441.5f)
                quadTo(451f, 396f, 416f, 361f)
                lineTo(291f, 236f)
                lineTo(488f, 236f)
                lineTo(644f, 80f)
                lineTo(719f, 155f)
                quadTo(757f, 193f, 777f, 242.5f)
                quadTo(797f, 292f, 798f, 346f)
                quadTo(797f, 400f, 777f, 449.5f)
                quadTo(757f, 499f, 719f, 537f)
                lineTo(634f, 622f)
                lineTo(634f, 880f)
                lineTo(194f, 880f)
                close()
                moveTo(381f, 665f)
                lineTo(180f, 464f)
                quadTo(170f, 454f, 165f, 441.5f)
                quadTo(160f, 429f, 160f, 415f)
                quadTo(160f, 401f, 165f, 388f)
                quadTo(170f, 375f, 180f, 365f)
                lineTo(257f, 287f)
                lineTo(374f, 403f)
                quadTo(401f, 430f, 415.5f, 464.5f)
                quadTo(430f, 499f, 430f, 537f)
                quadTo(430f, 572f, 417.5f, 605.5f)
                quadTo(405f, 639f, 381f, 665f)
                close()
            }
        }.build()
        return _SoundDetectionDogBarking!!
    }

@Suppress("ObjectPropertyName")
private var _SoundDetectionDogBarking: ImageVector? = null
