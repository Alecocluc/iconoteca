package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.C: ImageVector
    get() {
        if (_C != null) {
            return _C!!
        }
        _C = ImageVector.Builder(
            name = "C",
            defaultWidth = 384.dp,
            defaultHeight = 512.dp,
            viewportWidth = 384f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(329.1f, 142.9f)
                curveToRelative(-62.5f, -62.5f, -155.8f, -62.5f, -218.3f, 0f)
                reflectiveCurveToRelative(-62.5f, 163.8f, 0f, 226.3f)
                reflectiveCurveToRelative(155.8f, 62.5f, 218.3f, 0f)
                curveToRelative(12.5f, -12.5f, 32.8f, -12.5f, 45.3f, 0f)
                reflectiveCurveToRelative(12.5f, 32.8f, 0f, 45.3f)
                curveToRelative(-87.5f, 87.5f, -221.3f, 87.5f, -308.8f, 0f)
                reflectiveCurveToRelative(-87.5f, -229.3f, 0f, -316.8f)
                reflectiveCurveToRelative(221.3f, -87.5f, 308.8f, 0f)
                curveToRelative(12.5f, 12.5f, 12.5f, 32.8f, 0f, 45.3f)
                reflectiveCurveToRelative(-32.8f, 12.5f, -45.3f, 0f)
                close()
            }
        }.build()
        return _C!!
    }

@Suppress("ObjectPropertyName")
private var _C: ImageVector? = null
