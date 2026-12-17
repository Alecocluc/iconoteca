package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.Curtains: ImageVector
    get() {
        if (_Curtains != null) {
            return _Curtains!!
        }
        _Curtains = ImageVector.Builder(
            name = "Curtains",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(160f, 780f)
                lineTo(160f, 180f)
                quadTo(160f, 155.25f, 177.63f, 137.62f)
                quadTo(195.25f, 120f, 220f, 120f)
                lineTo(740f, 120f)
                quadTo(764.75f, 120f, 782.38f, 137.62f)
                quadTo(800f, 155.25f, 800f, 180f)
                lineTo(800f, 780f)
                lineTo(850f, 780f)
                quadTo(862.75f, 780f, 871.38f, 788.68f)
                quadTo(880f, 797.35f, 880f, 810.18f)
                quadTo(880f, 823f, 871.38f, 831.5f)
                quadTo(862.75f, 840f, 850f, 840f)
                lineTo(110f, 840f)
                quadTo(97.25f, 840f, 88.63f, 831.32f)
                quadTo(80f, 822.65f, 80f, 809.82f)
                quadTo(80f, 797f, 88.63f, 788.5f)
                quadTo(97.25f, 780f, 110f, 780f)
                lineTo(160f, 780f)
                close()
                moveTo(220f, 780f)
                lineTo(388f, 780f)
                quadTo(380f, 706f, 339f, 632f)
                quadTo(298f, 558f, 220f, 537f)
                lineTo(220f, 780f)
                close()
                moveTo(220f, 180f)
                lineTo(220f, 424f)
                quadTo(298f, 403f, 338.5f, 328.5f)
                quadTo(379f, 254f, 387f, 180f)
                lineTo(220f, 180f)
                close()
                moveTo(242f, 480f)
                quadTo(336f, 509f, 388.5f, 597.5f)
                quadTo(441f, 686f, 449f, 780f)
                lineTo(511f, 780f)
                quadTo(519f, 686f, 571f, 597.5f)
                quadTo(623f, 509f, 717f, 480f)
                quadTo(623f, 451f, 571f, 362.5f)
                quadTo(519f, 274f, 511f, 180f)
                lineTo(448f, 180f)
                quadTo(440f, 274f, 388f, 362.5f)
                quadTo(336f, 451f, 242f, 480f)
                close()
                moveTo(740f, 180f)
                lineTo(572f, 180f)
                quadTo(580f, 254f, 621f, 328.5f)
                quadTo(662f, 403f, 740f, 424f)
                lineTo(740f, 180f)
                close()
                moveTo(740f, 780f)
                lineTo(740f, 536f)
                quadTo(662f, 557f, 621f, 631.5f)
                quadTo(580f, 706f, 572f, 780f)
                lineTo(740f, 780f)
                close()
                moveTo(220f, 180f)
                lineTo(220f, 424f)
                lineTo(220f, 180f)
                close()
                moveTo(740f, 180f)
                lineTo(740f, 424f)
                lineTo(740f, 180f)
                close()
                moveTo(740f, 780f)
                lineTo(740f, 536f)
                lineTo(740f, 780f)
                close()
                moveTo(220f, 780f)
                lineTo(220f, 537f)
                lineTo(220f, 780f)
                close()
            }
        }.build()
        return _Curtains!!
    }

@Suppress("ObjectPropertyName")
private var _Curtains: ImageVector? = null
