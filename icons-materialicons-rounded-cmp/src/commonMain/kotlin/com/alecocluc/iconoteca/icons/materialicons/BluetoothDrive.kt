package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.BluetoothDrive: ImageVector
    get() {
        if (_BluetoothDrive != null) {
            return _BluetoothDrive!!
        }
        _BluetoothDrive = ImageVector.Builder(
            name = "BluetoothDrive",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(19.85f, 6f)
                lineToRelative(1.8f, -1.8f)
                curveToRelative(0.2f, -0.2f, 0.2f, -0.51f, 0f, -0.71f)
                lineTo(19.5f, 1.36f)
                curveToRelative(-0.32f, -0.31f, -0.85f, -0.09f, -0.85f, 0.35f)
                verticalLineToRelative(3.08f)
                lineTo(16.7f, 2.85f)
                arcToRelative(0.501f, 0.501f, 0f, false, false, -0.7f, 0f)
                curveToRelative(-0.19f, 0.19f, -0.19f, 0.51f, 0f, 0.7f)
                lineTo(18.44f, 6f)
                lineTo(16f, 8.44f)
                curveToRelative(-0.19f, 0.19f, -0.19f, 0.5f, 0f, 0.7f)
                curveToRelative(0.19f, 0.2f, 0.51f, 0.2f, 0.7f, 0f)
                lineToRelative(1.95f, -1.95f)
                verticalLineToRelative(3.09f)
                curveToRelative(0f, 0.45f, 0.54f, 0.67f, 0.85f, 0.35f)
                lineToRelative(2.14f, -2.15f)
                curveToRelative(0.2f, -0.2f, 0.19f, -0.51f, 0f, -0.71f)
                lineTo(19.85f, 6f)
                close()
                moveToRelative(-0.2f, -3.09f)
                lineToRelative(0.94f, 0.94f)
                lineToRelative(-0.94f, 0.94f)
                verticalLineTo(2.91f)
                close()
                moveToRelative(0f, 6.17f)
                verticalLineTo(7.2f)
                lineToRelative(0.94f, 0.94f)
                lineToRelative(-0.94f, 0.94f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15f, 10f)
                horizontalLineTo(4.81f)
                lineToRelative(1.04f, -3f)
                horizontalLineTo(15f)
                verticalLineTo(5f)
                horizontalLineTo(5.5f)
                curveToRelative(-0.66f, 0f, -1.21f, 0.42f, -1.42f, 1.01f)
                lineTo(2f, 12f)
                verticalLineToRelative(7.5f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                reflectiveCurveTo(5f, 20.33f, 5f, 19.5f)
                verticalLineTo(19f)
                horizontalLineToRelative(12f)
                verticalLineToRelative(0.5f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                reflectiveCurveToRelative(1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineTo(12f)
                horizontalLineToRelative(-3f)
                curveToRelative(-1.1f, 0f, -2f, -0.9f, -2f, -2f)
                close()
                moveToRelative(-8.5f, 6f)
                curveToRelative(-0.83f, 0f, -1.5f, -0.67f, -1.5f, -1.5f)
                reflectiveCurveTo(5.67f, 13f, 6.5f, 13f)
                reflectiveCurveToRelative(1.5f, 0.67f, 1.5f, 1.5f)
                reflectiveCurveTo(7.33f, 16f, 6.5f, 16f)
                close()
                moveToRelative(9f, 0f)
                curveToRelative(-0.83f, 0f, -1.5f, -0.67f, -1.5f, -1.5f)
                reflectiveCurveToRelative(0.67f, -1.5f, 1.5f, -1.5f)
                reflectiveCurveToRelative(1.5f, 0.67f, 1.5f, 1.5f)
                reflectiveCurveToRelative(-0.67f, 1.5f, -1.5f, 1.5f)
                close()
            }
        }.build()
        return _BluetoothDrive!!
    }

@Suppress("ObjectPropertyName")
private var _BluetoothDrive: ImageVector? = null
