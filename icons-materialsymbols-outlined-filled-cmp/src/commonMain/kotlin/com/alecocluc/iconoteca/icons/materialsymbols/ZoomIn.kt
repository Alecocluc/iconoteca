package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.ZoomIn: ImageVector
    get() {
        if (_ZoomIn != null) {
            return _ZoomIn!!
        }
        _ZoomIn = ImageVector.Builder(
            name = "ZoomIn",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(796f, 839f)
                lineTo(533f, 576f)
                quadTo(503f, 602f, 463.04f, 616.5f)
                quadTo(423.08f, 631f, 378f, 631f)
                quadTo(269.84f, 631f, 194.92f, 556f)
                quadTo(120f, 481f, 120f, 375f)
                quadTo(120f, 269f, 195f, 194f)
                quadTo(270f, 119f, 376.5f, 119f)
                quadTo(483f, 119f, 557.5f, 194f)
                quadTo(632f, 269f, 632f, 375.15f)
                quadTo(632f, 418f, 618f, 458f)
                quadTo(604f, 498f, 576f, 533f)
                lineTo(840f, 795f)
                lineTo(796f, 839f)
                close()
                moveTo(377f, 571f)
                quadTo(458.25f, 571f, 515.13f, 513.5f)
                quadTo(572f, 456f, 572f, 375f)
                quadTo(572f, 294f, 515.13f, 236.5f)
                quadTo(458.25f, 179f, 377f, 179f)
                quadTo(294.92f, 179f, 237.46f, 236.5f)
                quadTo(180f, 294f, 180f, 375f)
                quadTo(180f, 456f, 237.46f, 513.5f)
                quadTo(294.92f, 571f, 377f, 571f)
                close()
                moveTo(346f, 486f)
                lineTo(346f, 404f)
                lineTo(264f, 404f)
                lineTo(264f, 344f)
                lineTo(346f, 344f)
                lineTo(346f, 263f)
                lineTo(406f, 263f)
                lineTo(406f, 344f)
                lineTo(487f, 344f)
                lineTo(487f, 404f)
                lineTo(406f, 404f)
                lineTo(406f, 486f)
                lineTo(346f, 486f)
                close()
            }
        }.build()
        return _ZoomIn!!
    }

@Suppress("ObjectPropertyName")
private var _ZoomIn: ImageVector? = null
