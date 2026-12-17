package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.SoundDetectionDogBarking: ImageVector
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
                lineTo(194f, 464f)
                lineTo(254f, 464f)
                lineTo(254f, 820f)
                lineTo(574f, 820f)
                lineTo(574f, 597f)
                lineTo(676f, 495f)
                quadTo(706f, 465f, 722f, 426.5f)
                quadTo(738f, 388f, 738f, 346f)
                quadTo(738f, 304f, 721.5f, 265.5f)
                quadTo(705f, 227f, 676f, 198f)
                lineTo(644f, 165f)
                lineTo(513f, 296f)
                lineTo(333f, 296f)
                lineTo(280f, 349f)
                lineTo(237f, 307f)
                lineTo(308f, 236f)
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
