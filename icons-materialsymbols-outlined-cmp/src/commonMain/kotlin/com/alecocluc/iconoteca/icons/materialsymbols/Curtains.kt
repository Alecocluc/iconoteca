package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Curtains: ImageVector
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
                moveTo(80f, 840f)
                lineTo(80f, 780f)
                lineTo(160f, 780f)
                lineTo(160f, 120f)
                lineTo(800f, 120f)
                lineTo(800f, 780f)
                lineTo(880f, 780f)
                lineTo(880f, 840f)
                lineTo(80f, 840f)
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
