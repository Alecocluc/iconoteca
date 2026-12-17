package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.Light: ImageVector
    get() {
        if (_Light != null) {
            return _Light!!
        }
        _Light = ImageVector.Builder(
            name = "Light",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(10f, 17f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                reflectiveCurveToRelative(2f, -0.9f, 2f, -2f)
                horizontalLineToRelative(-4f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13f, 6.06f)
                verticalLineTo(3f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(3.06f)
                curveToRelative(-4.5f, 0.5f, -8f, 4.31f, -8f, 8.93f)
                curveTo(3f, 16.1f, 3.9f, 17f, 5.01f, 17f)
                horizontalLineTo(8f)
                curveToRelative(0f, 2.21f, 1.79f, 4f, 4f, 4f)
                reflectiveCurveToRelative(4f, -1.79f, 4f, -4f)
                horizontalLineToRelative(2.99f)
                curveToRelative(1.11f, 0f, 2.01f, -0.9f, 2.01f, -2.01f)
                curveToRelative(0f, -4.62f, -3.5f, -8.43f, -8f, -8.93f)
                close()
                moveTo(12f, 19f)
                curveToRelative(-1.1f, 0f, -2f, -0.9f, -2f, -2f)
                horizontalLineToRelative(4f)
                curveToRelative(0f, 1.1f, -0.9f, 2f, -2f, 2f)
                close()
                moveToRelative(0f, -4f)
                horizontalLineTo(5f)
                curveToRelative(0f, -3.86f, 3.14f, -7f, 7f, -7f)
                reflectiveCurveToRelative(7f, 3.14f, 7f, 7f)
                horizontalLineToRelative(-7f)
                close()
            }
        }.build()
        return _Light!!
    }

@Suppress("ObjectPropertyName")
private var _Light: ImageVector? = null
