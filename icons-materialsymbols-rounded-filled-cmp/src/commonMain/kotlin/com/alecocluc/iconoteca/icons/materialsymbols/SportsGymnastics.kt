package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.SportsGymnastics: ImageVector
    get() {
        if (_SportsGymnastics != null) {
            return _SportsGymnastics!!
        }
        _SportsGymnastics = ImageVector.Builder(
            name = "SportsGymnastics",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(489f, 852f)
                lineTo(470f, 482f)
                lineTo(321f, 430f)
                lineTo(70f, 430f)
                quadTo(57.25f, 430f, 48.63f, 421.32f)
                quadTo(40f, 412.65f, 40f, 399.82f)
                quadTo(40f, 387f, 48.63f, 378.5f)
                quadTo(57.25f, 370f, 70f, 370f)
                lineTo(283f, 370f)
                lineTo(536f, 189f)
                quadTo(546f, 182f, 556.96f, 183.47f)
                quadTo(567.92f, 184.93f, 575.96f, 193.73f)
                quadTo(584f, 204f, 583f, 217f)
                quadTo(582f, 230f, 571f, 238f)
                lineTo(448f, 326f)
                lineTo(545f, 360f)
                lineTo(865f, 172f)
                quadTo(873f, 167f, 882.92f, 169.13f)
                quadTo(892.84f, 171.26f, 900.92f, 180.48f)
                quadTo(909f, 189f, 907.47f, 200.34f)
                quadTo(905.94f, 211.68f, 896f, 219f)
                lineTo(574f, 453f)
                lineTo(552f, 852f)
                quadTo(551.2f, 863.79f, 541.6f, 871.89f)
                quadTo(532f, 880f, 518.15f, 880f)
                quadTo(506.49f, 880f, 498.11f, 871.89f)
                quadTo(489.73f, 863.79f, 489f, 852f)
                close()
                moveTo(240.08f, 313f)
                quadTo(210f, 313f, 188.5f, 291.58f)
                quadTo(167f, 270.16f, 167f, 240.08f)
                quadTo(167f, 210f, 188.42f, 188.5f)
                quadTo(209.84f, 167f, 239.92f, 167f)
                quadTo(270f, 167f, 291.5f, 188.42f)
                quadTo(313f, 209.84f, 313f, 239.92f)
                quadTo(313f, 270f, 291.58f, 291.5f)
                quadTo(270.16f, 313f, 240.08f, 313f)
                close()
            }
        }.build()
        return _SportsGymnastics!!
    }

@Suppress("ObjectPropertyName")
private var _SportsGymnastics: ImageVector? = null
