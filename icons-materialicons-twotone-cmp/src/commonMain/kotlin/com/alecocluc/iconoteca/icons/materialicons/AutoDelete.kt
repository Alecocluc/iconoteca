package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.AutoDelete: ImageVector
    get() {
        if (_AutoDelete != null) {
            return _AutoDelete!!
        }
        _AutoDelete = ImageVector.Builder(
            name = "AutoDelete",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(12f, 7f)
                horizontalLineTo(4f)
                verticalLineToRelative(10f)
                horizontalLineToRelative(5.08f)
                curveToRelative(-0.05f, -0.33f, -0.08f, -0.66f, -0.08f, -1f)
                curveToRelative(0f, -2.38f, 1.19f, -4.47f, 3f, -5.74f)
                verticalLineTo(7f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15f, 2f)
                horizontalLineToRelative(-3.5f)
                lineToRelative(-1f, -1f)
                horizontalLineToRelative(-5f)
                lineToRelative(-1f, 1f)
                horizontalLineTo(1f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(14f)
                close()
                moveToRelative(1f, 7f)
                curveToRelative(-0.7f, 0f, -1.37f, 0.1f, -2f, 0.29f)
                verticalLineTo(5f)
                horizontalLineTo(2f)
                verticalLineToRelative(12f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(5.68f)
                arcTo(6.999f, 6.999f, 0f, false, false, 23f, 16f)
                curveToRelative(0f, -3.87f, -3.13f, -7f, -7f, -7f)
                close()
                moveToRelative(-7f, 7f)
                curveToRelative(0f, 0.34f, 0.03f, 0.67f, 0.08f, 1f)
                horizontalLineTo(4f)
                verticalLineTo(7f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(3.26f)
                curveToRelative(-1.81f, 1.27f, -3f, 3.36f, -3f, 5.74f)
                close()
                moveToRelative(7f, 5f)
                curveToRelative(-2.76f, 0f, -5f, -2.24f, -5f, -5f)
                reflectiveCurveToRelative(2.24f, -5f, 5f, -5f)
                reflectiveCurveToRelative(5f, 2.24f, 5f, 5f)
                reflectiveCurveToRelative(-2.24f, 5f, -5f, 5f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16.5f, 12f)
                horizontalLineTo(15f)
                verticalLineToRelative(5f)
                lineToRelative(3.6f, 2.1f)
                lineToRelative(0.8f, -1.2f)
                lineToRelative(-2.9f, -1.7f)
                close()
            }
        }.build()
        return _AutoDelete!!
    }

@Suppress("ObjectPropertyName")
private var _AutoDelete: ImageVector? = null
