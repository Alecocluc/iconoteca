package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Restaurant: ImageVector
    get() {
        if (_Restaurant != null) {
            return _Restaurant!!
        }
        _Restaurant = ImageVector.Builder(
            name = "Restaurant",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(285f, 360f)
                lineTo(285f, 110f)
                quadTo(285f, 97.25f, 293.68f, 88.62f)
                quadTo(302.35f, 80f, 315.18f, 80f)
                quadTo(328f, 80f, 336.5f, 88.62f)
                quadTo(345f, 97.25f, 345f, 110f)
                lineTo(345f, 360f)
                lineTo(410f, 360f)
                lineTo(410f, 110f)
                quadTo(410f, 97.25f, 418.68f, 88.62f)
                quadTo(427.35f, 80f, 440.18f, 80f)
                quadTo(453f, 80f, 461.5f, 88.62f)
                quadTo(470f, 97.25f, 470f, 110f)
                lineTo(470f, 359.73f)
                quadTo(470f, 418f, 433.5f, 459.5f)
                quadTo(397f, 501f, 345f, 512f)
                lineTo(345f, 850f)
                quadTo(345f, 862.75f, 336.32f, 871.37f)
                quadTo(327.65f, 880f, 314.82f, 880f)
                quadTo(302f, 880f, 293.5f, 871.37f)
                quadTo(285f, 862.75f, 285f, 850f)
                lineTo(285f, 512f)
                quadTo(233f, 501f, 196.5f, 459.5f)
                quadTo(160f, 418f, 160f, 359.73f)
                lineTo(160f, 110f)
                quadTo(160f, 97.25f, 168.68f, 88.62f)
                quadTo(177.35f, 80f, 190.18f, 80f)
                quadTo(203f, 80f, 211.5f, 88.62f)
                quadTo(220f, 97.25f, 220f, 110f)
                lineTo(220f, 360f)
                lineTo(285f, 360f)
                close()
                moveTo(700f, 560f)
                lineTo(615f, 560f)
                quadTo(602.25f, 560f, 593.63f, 551.37f)
                quadTo(585f, 542.75f, 585f, 530f)
                lineTo(585f, 255f)
                quadTo(585f, 186f, 627.5f, 133f)
                quadTo(670f, 80f, 726f, 80f)
                quadTo(740f, 80f, 750f, 90.13f)
                quadTo(760f, 100.26f, 760f, 114f)
                lineTo(760f, 850f)
                quadTo(760f, 862.75f, 751.32f, 871.37f)
                quadTo(742.65f, 880f, 729.82f, 880f)
                quadTo(717f, 880f, 708.5f, 871.37f)
                quadTo(700f, 862.75f, 700f, 850f)
                lineTo(700f, 560f)
                close()
            }
        }.build()
        return _Restaurant!!
    }

@Suppress("ObjectPropertyName")
private var _Restaurant: ImageVector? = null
