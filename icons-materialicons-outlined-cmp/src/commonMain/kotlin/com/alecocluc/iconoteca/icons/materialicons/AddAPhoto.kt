package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.AddAPhoto: ImageVector
    get() {
        if (_AddAPhoto != null) {
            return _AddAPhoto!!
        }
        _AddAPhoto = ImageVector.Builder(
            name = "AddAPhoto",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21f, 6f)
                horizontalLineToRelative(-3.17f)
                lineTo(16f, 4f)
                horizontalLineToRelative(-6f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(5.12f)
                lineToRelative(1.83f, 2f)
                horizontalLineTo(21f)
                verticalLineToRelative(12f)
                horizontalLineTo(5f)
                verticalLineToRelative(-9f)
                horizontalLineTo(3f)
                verticalLineToRelative(9f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(16f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                verticalLineTo(8f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                close()
                moveTo(8f, 14f)
                curveToRelative(0f, 2.76f, 2.24f, 5f, 5f, 5f)
                reflectiveCurveToRelative(5f, -2.24f, 5f, -5f)
                reflectiveCurveToRelative(-2.24f, -5f, -5f, -5f)
                reflectiveCurveToRelative(-5f, 2.24f, -5f, 5f)
                close()
                moveToRelative(5f, -3f)
                curveToRelative(1.65f, 0f, 3f, 1.35f, 3f, 3f)
                reflectiveCurveToRelative(-1.35f, 3f, -3f, 3f)
                reflectiveCurveToRelative(-3f, -1.35f, -3f, -3f)
                reflectiveCurveToRelative(1.35f, -3f, 3f, -3f)
                close()
                moveTo(5f, 6f)
                horizontalLineToRelative(3f)
                verticalLineTo(4f)
                horizontalLineTo(5f)
                verticalLineTo(1f)
                horizontalLineTo(3f)
                verticalLineToRelative(3f)
                horizontalLineTo(0f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(2f)
                close()
            }
        }.build()
        return _AddAPhoto!!
    }

@Suppress("ObjectPropertyName")
private var _AddAPhoto: ImageVector? = null
