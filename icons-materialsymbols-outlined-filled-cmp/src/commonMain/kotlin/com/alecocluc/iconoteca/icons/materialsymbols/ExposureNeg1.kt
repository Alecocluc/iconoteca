package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.ExposureNeg1: ImageVector
    get() {
        if (_ExposureNeg1 != null) {
            return _ExposureNeg1!!
        }
        _ExposureNeg1 = ImageVector.Builder(
            name = "ExposureNeg1",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(400f, 550f)
                lineTo(120f, 550f)
                lineTo(120f, 490f)
                lineTo(400f, 490f)
                lineTo(400f, 550f)
                close()
                moveTo(650f, 760f)
                lineTo(650f, 293f)
                lineTo(551f, 364f)
                lineTo(516f, 311f)
                lineTo(669f, 200f)
                lineTo(720f, 200f)
                lineTo(720f, 760f)
                lineTo(650f, 760f)
                close()
            }
        }.build()
        return _ExposureNeg1!!
    }

@Suppress("ObjectPropertyName")
private var _ExposureNeg1: ImageVector? = null
