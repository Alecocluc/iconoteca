package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.FireExtinguisher: ImageVector
    get() {
        if (_FireExtinguisher != null) {
            return _FireExtinguisher!!
        }
        _FireExtinguisher = ImageVector.Builder(
            name = "FireExtinguisher",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7f, 19f)
                horizontalLineToRelative(10f)
                verticalLineToRelative(1f)
                curveToRelative(0f, 1.1f, -0.9f, 2f, -2f, 2f)
                horizontalLineTo(9f)
                curveToRelative(-1.1f, 0f, -2f, -0.9f, -2f, -2f)
                verticalLineToRelative(-1f)
                close()
                moveToRelative(0f, -1f)
                horizontalLineToRelative(10f)
                verticalLineToRelative(-5f)
                horizontalLineTo(7f)
                verticalLineToRelative(5f)
                close()
                moveTo(17f, 4.23f)
                verticalLineToRelative(3.54f)
                curveToRelative(0f, 0.63f, -0.58f, 1.11f, -1.21f, 0.98f)
                lineToRelative(-1.94f, -0.41f)
                curveToRelative(0f, 0.02f, 0f, 0.01f, -0.01f, 0.03f)
                arcTo(5.07f, 5.07f, 0f, false, true, 16.9f, 12f)
                horizontalLineTo(7.1f)
                curveToRelative(0.34f, -1.66f, 1.52f, -3.02f, 3.07f, -3.64f)
                curveToRelative(-0.33f, -0.26f, -0.6f, -0.58f, -0.8f, -0.95f)
                lineTo(5.49f, 6.6f)
                arcTo(0.61f, 0.61f, 0f, false, true, 5f, 6f)
                curveToRelative(0f, -0.29f, 0.2f, -0.54f, 0.49f, -0.6f)
                lineToRelative(3.88f, -0.81f)
                curveTo(9.87f, 3.65f, 10.86f, 3f, 12f, 3f)
                curveToRelative(0.7f, 0f, 1.34f, 0.25f, 1.85f, 0.66f)
                lineToRelative(1.94f, -0.41f)
                curveToRelative(0.63f, -0.13f, 1.21f, 0.35f, 1.21f, 0.98f)
                close()
                moveTo(13f, 6f)
                curveToRelative(-0.03f, -0.59f, -0.45f, -1f, -1f, -1f)
                reflectiveCurveToRelative(-1f, 0.45f, -1f, 1f)
                reflectiveCurveToRelative(0.45f, 1f, 1f, 1f)
                reflectiveCurveToRelative(1f, -0.45f, 1f, -1f)
                close()
            }
        }.build()
        return _FireExtinguisher!!
    }

@Suppress("ObjectPropertyName")
private var _FireExtinguisher: ImageVector? = null
