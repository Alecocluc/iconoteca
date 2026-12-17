package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.SwipeVertical: ImageVector
    get() {
        if (_SwipeVertical != null) {
            return _SwipeVertical!!
        }
        _SwipeVertical = ImageVector.Builder(
            name = "SwipeVertical",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 880f)
                lineTo(80f, 840f)
                lineTo(173f, 840f)
                quadTo(111f, 762f, 75.5f, 671f)
                quadTo(40f, 580f, 40f, 480f)
                quadTo(40f, 380f, 75.5f, 289f)
                quadTo(111f, 198f, 173f, 120f)
                lineTo(80f, 120f)
                lineTo(80f, 80f)
                lineTo(260f, 80f)
                lineTo(260f, 260f)
                lineTo(220f, 260f)
                lineTo(220f, 127f)
                quadTo(155f, 202f, 117.5f, 291.5f)
                quadTo(80f, 381f, 80f, 480f)
                quadTo(80f, 579f, 117.5f, 668.5f)
                quadTo(155f, 758f, 220f, 833f)
                lineTo(220f, 700f)
                lineTo(260f, 700f)
                lineTo(260f, 880f)
                lineTo(80f, 880f)
                close()
                moveTo(295f, 706f)
                lineTo(313f, 638f)
                lineTo(454f, 627f)
                lineTo(327f, 280f)
                lineTo(384f, 258f)
                lineTo(538f, 681f)
                lineTo(410f, 693f)
                lineTo(606f, 784f)
                lineTo(879f, 685f)
                lineTo(773f, 394f)
                lineTo(830f, 372f)
                lineTo(955f, 720f)
                lineTo(604f, 849f)
                lineTo(295f, 706f)
                close()
                moveTo(563f, 555f)
                lineTo(495f, 367f)
                lineTo(551f, 347f)
                lineTo(619f, 535f)
                lineTo(563f, 555f)
                close()
                moveTo(681f, 512f)
                lineTo(627f, 362f)
                lineTo(683f, 341f)
                lineTo(738f, 492f)
                lineTo(681f, 512f)
                close()
                moveTo(674f, 617f)
                close()
            }
        }.build()
        return _SwipeVertical!!
    }

@Suppress("ObjectPropertyName")
private var _SwipeVertical: ImageVector? = null
