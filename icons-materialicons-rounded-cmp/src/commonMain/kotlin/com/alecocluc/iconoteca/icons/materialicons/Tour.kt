package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.Tour: ImageVector
    get() {
        if (_Tour != null) {
            return _Tour!!
        }
        _Tour = ImageVector.Builder(
            name = "Tour",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20.45f, 5.37f)
                arcTo(0.999f, 0.999f, 0f, false, false, 19.52f, 4f)
                horizontalLineTo(7f)
                verticalLineTo(3f)
                curveToRelative(0f, -0.55f, -0.45f, -1f, -1f, -1f)
                reflectiveCurveToRelative(-1f, 0.45f, -1f, 1f)
                verticalLineToRelative(19f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-8f)
                horizontalLineToRelative(12.52f)
                curveToRelative(0.71f, 0f, 1.19f, -0.71f, 0.93f, -1.37f)
                lineTo(19f, 9f)
                lineToRelative(1.45f, -3.63f)
                close()
                moveTo(15f, 9f)
                curveToRelative(0f, 1.1f, -0.9f, 2f, -2f, 2f)
                reflectiveCurveToRelative(-2f, -0.9f, -2f, -2f)
                reflectiveCurveToRelative(0.9f, -2f, 2f, -2f)
                reflectiveCurveToRelative(2f, 0.9f, 2f, 2f)
                close()
            }
        }.build()
        return _Tour!!
    }

@Suppress("ObjectPropertyName")
private var _Tour: ImageVector? = null
