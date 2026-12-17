package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.LinkedCamera: ImageVector
    get() {
        if (_LinkedCamera != null) {
            return _LinkedCamera!!
        }
        _LinkedCamera = ImageVector.Builder(
            name = "LinkedCamera",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9f, 14f)
                arcToRelative(3f, 3f, 0f, true, false, 6f, 0f)
                arcToRelative(3f, 3f, 0f, true, false, -6f, 0f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18f, 8f)
                horizontalLineToRelative(1.33f)
                curveToRelative(0f, -1.84f, -1.49f, -3.33f, -3.33f, -3.33f)
                verticalLineTo(6f)
                curveToRelative(1.11f, 0f, 2f, 0.89f, 2f, 2f)
                close()
                moveToRelative(2.67f, 0f)
                horizontalLineTo(22f)
                curveToRelative(0f, -3.31f, -2.69f, -6f, -6f, -6f)
                verticalLineToRelative(1.33f)
                curveToRelative(2.58f, 0f, 4.67f, 2.09f, 4.67f, 4.67f)
                close()
                moveTo(15f, 7f)
                verticalLineTo(4f)
                horizontalLineTo(9f)
                lineTo(7.17f, 6f)
                horizontalLineTo(2f)
                verticalLineToRelative(16f)
                horizontalLineToRelative(20f)
                verticalLineTo(9f)
                horizontalLineToRelative(-5f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                close()
                moveToRelative(-3f, 12f)
                curveToRelative(-2.76f, 0f, -5f, -2.24f, -5f, -5f)
                reflectiveCurveToRelative(2.24f, -5f, 5f, -5f)
                reflectiveCurveToRelative(5f, 2.24f, 5f, 5f)
                reflectiveCurveToRelative(-2.24f, 5f, -5f, 5f)
                close()
            }
        }.build()
        return _LinkedCamera!!
    }

@Suppress("ObjectPropertyName")
private var _LinkedCamera: ImageVector? = null
