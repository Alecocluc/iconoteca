package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.WaterPump: ImageVector
    get() {
        if (_WaterPump != null) {
            return _WaterPump!!
        }
        _WaterPump = ImageVector.Builder(
            name = "WaterPump",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 376f)
                lineTo(448f, 423f)
                quadTo(424f, 459f, 417f, 475f)
                quadTo(410f, 491f, 410f, 514f)
                quadTo(410f, 543f, 430.5f, 563.5f)
                quadTo(451f, 584f, 480f, 584f)
                quadTo(509f, 584f, 529.5f, 563.5f)
                quadTo(550f, 543f, 550f, 514f)
                quadTo(550f, 491f, 543f, 475f)
                quadTo(536f, 459f, 512f, 423f)
                lineTo(480f, 376f)
                close()
                moveTo(303f, 657f)
                quadTo(230f, 584f, 230f, 480f)
                quadTo(230f, 376f, 303f, 303f)
                quadTo(376f, 230f, 480f, 230f)
                quadTo(584f, 230f, 657f, 303f)
                quadTo(730f, 376f, 730f, 480f)
                quadTo(730f, 584f, 657f, 657f)
                quadTo(584f, 730f, 480f, 730f)
                quadTo(376f, 730f, 303f, 657f)
                close()
                moveTo(860f, 480f)
                lineTo(860f, 440f)
                lineTo(787f, 440f)
                quadTo(776f, 360f, 729.5f, 296.5f)
                quadTo(683f, 233f, 613f, 200f)
                lineTo(860f, 200f)
                lineTo(860f, 160f)
                lineTo(920f, 160f)
                lineTo(920f, 480f)
                lineTo(860f, 480f)
                close()
                moveTo(40f, 800f)
                lineTo(40f, 480f)
                lineTo(100f, 480f)
                lineTo(100f, 520f)
                lineTo(173f, 520f)
                quadTo(184f, 600f, 230.5f, 663.5f)
                quadTo(277f, 727f, 347f, 760f)
                lineTo(100f, 760f)
                lineTo(100f, 800f)
                lineTo(40f, 800f)
                close()
            }
        }.build()
        return _WaterPump!!
    }

@Suppress("ObjectPropertyName")
private var _WaterPump: ImageVector? = null
