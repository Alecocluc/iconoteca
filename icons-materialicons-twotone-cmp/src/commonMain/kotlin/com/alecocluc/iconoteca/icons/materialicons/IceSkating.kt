package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.IceSkating: ImageVector
    get() {
        if (_IceSkating != null) {
            return _IceSkating!!
        }
        _IceSkating = ImageVector.Builder(
            name = "IceSkating",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(5f, 16f)
                verticalLineTo(5f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(1f)
                horizontalLineTo(8.5f)
                curveToRelative(-0.28f, 0f, -0.5f, 0.22f, -0.5f, 0.5f)
                reflectiveCurveToRelative(0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineTo(10f)
                lineToRelative(0.1f, 1f)
                horizontalLineTo(8.5f)
                curveToRelative(-0.28f, 0f, -0.5f, 0.22f, -0.5f, 0.5f)
                reflectiveCurveToRelative(0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(1.81f)
                curveToRelative(0.45f, 1.12f, 1.4f, 2.01f, 2.6f, 2.36f)
                lineToRelative(2.62f, 0.73f)
                curveTo(16.4f, 12.33f, 17f, 13.1f, 17f, 14f)
                verticalLineToRelative(2f)
                horizontalLineTo(5f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21f, 17f)
                curveToRelative(0f, 1.66f, -1.34f, 3f, -3f, 3f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(-4f)
                arcToRelative(3.96f, 3.96f, 0f, false, false, -2.91f, -3.82f)
                lineToRelative(-2.62f, -0.74f)
                curveTo(12.62f, 9.19f, 12f, 8.39f, 12f, 7.5f)
                verticalLineTo(3f)
                horizontalLineTo(3f)
                verticalLineToRelative(15f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(2f)
                horizontalLineTo(2f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(16f)
                curveToRelative(2.76f, 0f, 5f, -2.24f, 5f, -5f)
                horizontalLineToRelative(-2f)
                close()
                moveTo(5f, 16f)
                verticalLineTo(5f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(1f)
                horizontalLineTo(8.5f)
                curveToRelative(-0.28f, 0f, -0.5f, 0.22f, -0.5f, 0.5f)
                reflectiveCurveToRelative(0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineTo(10f)
                lineToRelative(0.1f, 1f)
                horizontalLineTo(8.5f)
                curveToRelative(-0.28f, 0f, -0.5f, 0.22f, -0.5f, 0.5f)
                reflectiveCurveToRelative(0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(1.81f)
                curveToRelative(0.45f, 1.12f, 1.4f, 2.01f, 2.6f, 2.36f)
                lineToRelative(2.62f, 0.73f)
                curveTo(16.4f, 12.33f, 17f, 13.1f, 17f, 14f)
                verticalLineToRelative(2f)
                horizontalLineTo(5f)
                close()
                moveToRelative(9f, 4f)
                horizontalLineTo(8f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(2f)
                close()
            }
        }.build()
        return _IceSkating!!
    }

@Suppress("ObjectPropertyName")
private var _IceSkating: ImageVector? = null
