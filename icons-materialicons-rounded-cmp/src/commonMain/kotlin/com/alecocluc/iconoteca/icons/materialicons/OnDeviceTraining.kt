package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.OnDeviceTraining: ImageVector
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
            ) {
                moveTo(11.5f, 17f)
                horizontalLineToRelative(1f)
                curveToRelative(0.28f, 0f, 0.5f, -0.22f, 0.5f, -0.5f)
                reflectiveCurveToRelative(-0.22f, -0.5f, -0.5f, -0.5f)
                horizontalLineToRelative(-1f)
                curveToRelative(-0.28f, 0f, -0.5f, 0.22f, -0.5f, 0.5f)
                reflectiveCurveToRelative(0.22f, 0.5f, 0.5f, 0.5f)
                close()
                moveToRelative(0.02f, -5.94f)
                curveToRelative(-0.71f, 0.16f, -1.29f, 0.74f, -1.46f, 1.44f)
                curveToRelative(-0.23f, 0.94f, 0.21f, 1.8f, 0.94f, 2.22f)
                verticalLineToRelative(0.53f)
                curveToRelative(0f, 0.14f, 0.11f, 0.25f, 0.25f, 0.25f)
                horizontalLineToRelative(1.5f)
                curveToRelative(0.14f, 0f, 0.25f, -0.11f, 0.25f, -0.25f)
                verticalLineToRelative(-0.53f)
                curveToRelative(0.6f, -0.35f, 1f, -0.98f, 1f, -1.72f)
                arcToRelative(2f, 2f, 0f, false, false, -2.48f, -1.94f)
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
                moveTo(18f, 18f)
                horizontalLineTo(6f)
                verticalLineTo(6f)
                horizontalLineToRelative(12f)
                verticalLineToRelative(12f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15.33f, 15.27f)
                curveToRelative(0.36f, 0.36f, 0.99f, 0.26f, 1.21f, -0.2f)
                curveToRelative(0.29f, -0.63f, 0.46f, -1.33f, 0.46f, -2.07f)
                reflectiveCurveToRelative(-0.17f, -1.44f, -0.46f, -2.07f)
                arcToRelative(0.748f, 0.748f, 0f, false, false, -1.21f, -0.2f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.15f, 0.84f)
                curveToRelative(0.2f, 0.44f, 0.31f, 0.92f, 0.31f, 1.43f)
                reflectiveCurveToRelative(-0.11f, 0.99f, -0.31f, 1.43f)
                curveToRelative(-0.12f, 0.29f, -0.07f, 0.62f, 0.15f, 0.84f)
                close()
                moveToRelative(-6.66f, 0f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.15f, -0.84f)
                curveToRelative(-0.21f, -0.44f, -0.32f, -0.92f, -0.32f, -1.43f)
                curveToRelative(0f, -1.93f, 1.57f, -3.5f, 3.5f, -3.5f)
                verticalLineToRelative(0.69f)
                curveToRelative(0f, 0.22f, 0.25f, 0.33f, 0.42f, 0.19f)
                lineToRelative(1.62f, -1.44f)
                curveToRelative(0.11f, -0.1f, 0.11f, -0.27f, 0f, -0.37f)
                lineToRelative(-1.62f, -1.44f)
                curveToRelative(-0.17f, -0.15f, -0.42f, -0.04f, -0.42f, 0.18f)
                verticalLineTo(8f)
                curveToRelative(-2.76f, 0f, -5f, 2.24f, -5f, 5f)
                curveToRelative(0f, 0.74f, 0.17f, 1.44f, 0.46f, 2.07f)
                curveToRelative(0.22f, 0.47f, 0.84f, 0.57f, 1.21f, 0.2f)
                close()
            }
        }.build()
        return _OnDeviceTraining!!
    }

@Suppress("ObjectPropertyName")
private var _OnDeviceTraining: ImageVector? = null
