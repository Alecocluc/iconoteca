package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.PhotoCameraFront: ImageVector
    get() {
        if (_PhotoCameraFront != null) {
            return _PhotoCameraFront!!
        }
        _PhotoCameraFront = ImageVector.Builder(
            name = "PhotoCameraFront",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveToRelative(15.95f, 7f)
                lineToRelative(-1.83f, -2f)
                horizontalLineTo(9.88f)
                lineTo(8.05f, 7f)
                horizontalLineTo(4f)
                verticalLineToRelative(12f)
                horizontalLineToRelative(16f)
                verticalLineTo(7f)
                horizontalLineToRelative(-4.05f)
                close()
                moveTo(12f, 9f)
                curveToRelative(1.1f, 0f, 2f, 0.9f, 2f, 2f)
                reflectiveCurveToRelative(-0.9f, 2f, -2f, 2f)
                reflectiveCurveToRelative(-2f, -0.9f, -2f, -2f)
                reflectiveCurveToRelative(0.9f, -2f, 2f, -2f)
                close()
                moveToRelative(4f, 8f)
                horizontalLineTo(8f)
                verticalLineToRelative(-0.57f)
                curveToRelative(0f, -0.81f, 0.48f, -1.53f, 1.22f, -1.85f)
                arcToRelative(6.95f, 6.95f, 0f, false, true, 5.56f, 0f)
                arcTo(2.01f, 2.01f, 0f, false, true, 16f, 16.43f)
                verticalLineTo(17f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20f, 5f)
                horizontalLineToRelative(-3.17f)
                lineTo(15f, 3f)
                horizontalLineTo(9f)
                lineTo(7.17f, 5f)
                horizontalLineTo(4f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                verticalLineToRelative(12f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(16f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                verticalLineTo(7f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                close()
                moveToRelative(0f, 14f)
                horizontalLineTo(4f)
                verticalLineTo(7f)
                horizontalLineToRelative(4.05f)
                lineToRelative(1.83f, -2f)
                horizontalLineToRelative(4.24f)
                lineToRelative(1.83f, 2f)
                horizontalLineTo(20f)
                verticalLineToRelative(12f)
                close()
                moveToRelative(-8f, -6f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                reflectiveCurveToRelative(-0.9f, -2f, -2f, -2f)
                reflectiveCurveToRelative(-2f, 0.9f, -2f, 2f)
                reflectiveCurveToRelative(0.9f, 2f, 2f, 2f)
                close()
                moveToRelative(2.78f, 1.58f)
                arcToRelative(6.95f, 6.95f, 0f, false, false, -5.56f, 0f)
                arcTo(2.01f, 2.01f, 0f, false, false, 8f, 16.43f)
                verticalLineTo(17f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(-0.57f)
                curveToRelative(0f, -0.81f, -0.48f, -1.53f, -1.22f, -1.85f)
                close()
            }
        }.build()
        return _PhotoCameraFront!!
    }

@Suppress("ObjectPropertyName")
private var _PhotoCameraFront: ImageVector? = null
