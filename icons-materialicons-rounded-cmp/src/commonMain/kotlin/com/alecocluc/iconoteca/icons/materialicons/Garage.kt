package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.Garage: ImageVector
    get() {
        if (_Garage != null) {
            return _Garage!!
        }
        _Garage = ImageVector.Builder(
            name = "Garage",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14f, 13f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 13f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(8.33f, 7.5f)
                lineToRelative(-0.66f, 2f)
                horizontalLineToRelative(8.66f)
                lineToRelative(-0.66f, -2f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20f, 2f)
                horizontalLineTo(4f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                verticalLineToRelative(16f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(16f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                verticalLineTo(4f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                close()
                moveToRelative(-1f, 15.69f)
                curveToRelative(0f, 0.45f, -0.35f, 0.81f, -0.78f, 0.81f)
                horizontalLineToRelative(-0.44f)
                curveToRelative(-0.44f, 0f, -0.78f, -0.36f, -0.78f, -0.81f)
                verticalLineTo(16.5f)
                horizontalLineTo(7f)
                verticalLineToRelative(1.19f)
                curveToRelative(0f, 0.45f, -0.35f, 0.81f, -0.78f, 0.81f)
                horizontalLineToRelative(-0.44f)
                curveToRelative(-0.43f, 0f, -0.78f, -0.36f, -0.78f, -0.81f)
                verticalLineToRelative(-6.5f)
                curveToRelative(0.82f, -2.47f, 1.34f, -4.03f, 1.56f, -4.69f)
                curveToRelative(0.05f, -0.16f, 0.12f, -0.29f, 0.19f, -0.4f)
                curveToRelative(0.02f, -0.02f, 0.03f, -0.04f, 0.05f, -0.06f)
                curveToRelative(0.38f, -0.53f, 0.92f, -0.54f, 0.92f, -0.54f)
                horizontalLineToRelative(8.56f)
                reflectiveCurveToRelative(0.54f, 0.01f, 0.92f, 0.53f)
                curveToRelative(0.02f, 0.03f, 0.03f, 0.05f, 0.05f, 0.07f)
                curveToRelative(0.07f, 0.11f, 0.14f, 0.24f, 0.19f, 0.4f)
                curveToRelative(0.22f, 0.66f, 0.74f, 2.23f, 1.56f, 4.69f)
                verticalLineToRelative(6.5f)
                close()
            }
        }.build()
        return _Garage!!
    }

@Suppress("ObjectPropertyName")
private var _Garage: ImageVector? = null
