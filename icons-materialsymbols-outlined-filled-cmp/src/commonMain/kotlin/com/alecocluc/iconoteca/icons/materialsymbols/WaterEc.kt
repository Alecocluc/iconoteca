package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.WaterEc: ImageVector
    get() {
        if (_WaterEc != null) {
            return _WaterEc!!
        }
        _WaterEc = ImageVector.Builder(
            name = "WaterEc",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(450f, 710f)
                lineTo(475f, 710f)
                lineTo(621f, 490f)
                lineTo(510f, 490f)
                lineTo(510f, 330f)
                lineTo(485f, 330f)
                lineTo(339f, 550f)
                lineTo(450f, 550f)
                lineTo(450f, 710f)
                close()
                moveTo(251.5f, 786f)
                quadTo(160f, 692f, 160f, 552f)
                quadTo(160f, 452f, 239.5f, 334.5f)
                quadTo(319f, 217f, 480f, 80f)
                quadTo(641f, 217f, 720.5f, 334.5f)
                quadTo(800f, 452f, 800f, 552f)
                quadTo(800f, 692f, 708.5f, 786f)
                quadTo(617f, 880f, 480f, 880f)
                quadTo(343f, 880f, 251.5f, 786f)
                close()
            }
        }.build()
        return _WaterEc!!
    }

@Suppress("ObjectPropertyName")
private var _WaterEc: ImageVector? = null
