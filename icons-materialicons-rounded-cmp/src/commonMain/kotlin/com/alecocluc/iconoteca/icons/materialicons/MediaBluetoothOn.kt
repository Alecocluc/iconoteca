package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.MediaBluetoothOn: ImageVector
    get() {
        if (_MediaBluetoothOn != null) {
            return _MediaBluetoothOn!!
        }
        _MediaBluetoothOn = ImageVector.Builder(
            name = "MediaBluetoothOn",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(9f, 5f)
                lineToRelative(0.01f, 8.55f)
                curveToRelative(-0.6f, -0.34f, -1.28f, -0.55f, -2f, -0.55f)
                arcToRelative(4.001f, 4.001f, 0f, true, false, 0f, 8f)
                curveTo(9.23f, 21f, 11f, 19.21f, 11f, 17f)
                verticalLineTo(7f)
                horizontalLineToRelative(2f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                reflectiveCurveToRelative(-0.9f, -2f, -2f, -2f)
                horizontalLineToRelative(-2f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                close()
                moveToRelative(11.29f, 6.72f)
                lineToRelative(-2.47f, -2.47f)
                curveToRelative(-0.32f, -0.31f, -0.85f, -0.09f, -0.85f, 0.35f)
                verticalLineToRelative(3.94f)
                lineToRelative(-2.33f, -2.33f)
                arcToRelative(0.61f, 0.61f, 0f, false, false, -0.85f, 0f)
                arcToRelative(0.61f, 0.61f, 0f, false, false, 0f, 0.85f)
                lineTo(16.73f, 15f)
                lineToRelative(-2.93f, 2.93f)
                arcToRelative(0.61f, 0.61f, 0f, false, false, 0f, 0.85f)
                curveToRelative(0.23f, 0.23f, 0.61f, 0.23f, 0.85f, 0f)
                lineToRelative(2.33f, -2.33f)
                verticalLineToRelative(3.94f)
                curveToRelative(0f, 0.45f, 0.54f, 0.67f, 0.85f, 0.35f)
                lineToRelative(2.46f, -2.46f)
                arcToRelative(0.996f, 0.996f, 0f, false, false, 0f, -1.41f)
                lineTo(18.42f, 15f)
                lineToRelative(1.87f, -1.86f)
                curveToRelative(0.39f, -0.39f, 0.39f, -1.03f, 0f, -1.42f)
                close()
                moveToRelative(-2.12f, -0.42f)
                lineToRelative(1.13f, 1.13f)
                lineToRelative(-1.13f, 1.13f)
                verticalLineTo(11.3f)
                close()
                moveToRelative(1.13f, 6.27f)
                lineToRelative(-1.13f, 1.13f)
                verticalLineToRelative(-2.26f)
                lineToRelative(1.13f, 1.13f)
                close()
            }
        }.build()
        return _MediaBluetoothOn!!
    }

@Suppress("ObjectPropertyName")
private var _MediaBluetoothOn: ImageVector? = null
