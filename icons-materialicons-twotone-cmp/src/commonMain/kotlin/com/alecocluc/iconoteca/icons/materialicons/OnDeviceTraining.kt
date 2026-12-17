package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.OnDeviceTraining: ImageVector
    get() {
        if (_OnDeviceTraining != null) {
            return _OnDeviceTraining!!
        }
        _OnDeviceTraining = ImageVector.Builder(
            name = "OnDeviceTraining",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(6f, 20f)
                horizontalLineToRelative(12f)
                verticalLineToRelative(1f)
                horizontalLineTo(6f)
                close()
                moveTo(6f, 3f)
                horizontalLineToRelative(12f)
                verticalLineToRelative(1f)
                horizontalLineTo(6f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11f, 16f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(-2f)
                close()
                moveToRelative(1f, -5f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                curveToRelative(0f, 0.74f, 0.4f, 1.38f, 1f, 1.72f)
                verticalLineToRelative(0.78f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-0.78f)
                curveToRelative(0.6f, -0.35f, 1f, -0.98f, 1f, -1.72f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18f, 1.01f)
                lineTo(6f, 1f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                verticalLineToRelative(18f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(12f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                verticalLineTo(3f)
                curveToRelative(0f, -1.1f, -0.9f, -1.99f, -2f, -1.99f)
                close()
                moveTo(18f, 21f)
                horizontalLineTo(6f)
                verticalLineToRelative(-1f)
                horizontalLineToRelative(12f)
                verticalLineToRelative(1f)
                close()
                moveToRelative(0f, -3f)
                horizontalLineTo(6f)
                verticalLineTo(6f)
                horizontalLineToRelative(12f)
                verticalLineToRelative(12f)
                close()
                moveToRelative(0f, -14f)
                horizontalLineTo(6f)
                verticalLineTo(3f)
                horizontalLineToRelative(12f)
                verticalLineToRelative(1f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16.01f, 15.95f)
                curveToRelative(0.62f, -0.83f, 0.99f, -1.84f, 0.99f, -2.95f)
                reflectiveCurveToRelative(-0.37f, -2.12f, -0.99f, -2.95f)
                lineToRelative(-1.07f, 1.07f)
                curveToRelative(0.35f, 0.54f, 0.56f, 1.19f, 0.56f, 1.88f)
                reflectiveCurveToRelative(-0.21f, 1.34f, -0.56f, 1.88f)
                lineToRelative(1.07f, 1.07f)
                close()
                moveToRelative(-6.95f, -1.07f)
                curveToRelative(-0.35f, -0.54f, -0.56f, -1.19f, -0.56f, -1.88f)
                curveToRelative(0f, -1.93f, 1.57f, -3.5f, 3.5f, -3.5f)
                verticalLineToRelative(1.25f)
                lineToRelative(2.25f, -2f)
                lineToRelative(-2.25f, -2f)
                verticalLineTo(8f)
                curveToRelative(-2.76f, 0f, -5f, 2.24f, -5f, 5f)
                curveToRelative(0f, 1.11f, 0.37f, 2.12f, 0.99f, 2.95f)
                lineToRelative(1.07f, -1.07f)
                close()
            }
        }.build()
        return _OnDeviceTraining!!
    }

@Suppress("ObjectPropertyName")
private var _OnDeviceTraining: ImageVector? = null
