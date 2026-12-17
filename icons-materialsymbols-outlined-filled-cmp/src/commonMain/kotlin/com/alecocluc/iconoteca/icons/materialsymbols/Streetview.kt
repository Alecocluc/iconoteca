package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Streetview: ImageVector
    get() {
        if (_Streetview != null) {
            return _Streetview!!
        }
        _Streetview = ImageVector.Builder(
            name = "Streetview",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(578.5f, 381.5f)
                quadTo(520f, 323f, 520f, 240f)
                quadTo(520f, 157f, 578.5f, 98.5f)
                quadTo(637f, 40f, 720f, 40f)
                quadTo(803f, 40f, 861.5f, 98.5f)
                quadTo(920f, 157f, 920f, 240f)
                quadTo(920f, 323f, 861.5f, 381.5f)
                quadTo(803f, 440f, 720f, 440f)
                quadTo(637f, 440f, 578.5f, 381.5f)
                close()
                moveTo(147f, 813f)
                quadTo(134f, 804f, 127f, 790f)
                quadTo(120f, 776f, 120f, 760f)
                lineTo(120f, 200f)
                quadTo(120f, 166f, 143f, 143f)
                quadTo(166f, 120f, 200f, 120f)
                lineTo(469f, 120f)
                quadTo(455f, 145f, 447.5f, 175f)
                quadTo(440f, 205f, 440f, 240f)
                quadTo(440f, 296f, 462f, 348f)
                quadTo(484f, 400f, 522f, 438f)
                lineTo(147f, 813f)
                close()
                moveTo(480f, 840f)
                lineTo(480f, 622f)
                quadTo(480f, 578f, 506.5f, 544.5f)
                quadTo(533f, 511f, 576f, 503f)
                quadTo(608f, 495f, 645f, 492.5f)
                quadTo(682f, 490f, 720f, 490f)
                quadTo(755f, 490f, 784.5f, 492f)
                quadTo(814f, 494f, 840f, 500f)
                lineTo(840f, 760f)
                quadTo(840f, 794f, 817f, 817f)
                quadTo(794f, 840f, 760f, 840f)
                lineTo(480f, 840f)
                close()
            }
        }.build()
        return _Streetview!!
    }

@Suppress("ObjectPropertyName")
private var _Streetview: ImageVector? = null
