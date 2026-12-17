package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.MediaBluetoothOff: ImageVector
    get() {
        if (_MediaBluetoothOff != null) {
            return _MediaBluetoothOff!!
        }
        _MediaBluetoothOff = ImageVector.Builder(
            name = "MediaBluetoothOff",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9f, 6.17f)
                verticalLineTo(5f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(2f)
                curveToRelative(1.1f, 0f, 2f, 0.9f, 2f, 2f)
                reflectiveCurveToRelative(-0.9f, 2f, -2f, 2f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(1.17f)
                lineToRelative(-2f, -2f)
                close()
                moveTo(19.42f, 15f)
                lineToRelative(2.18f, 2.17f)
                curveToRelative(0.22f, 0.22f, 0.22f, 0.58f, 0f, 0.8f)
                curveToRelative(-0.22f, 0.22f, -0.58f, 0.22f, -0.8f, 0f)
                lineToRelative(-5.98f, -5.98f)
                arcToRelative(0.567f, 0.567f, 0f, false, true, 0f, -0.8f)
                curveToRelative(0.22f, -0.22f, 0.58f, -0.22f, 0.8f, 0f)
                lineToRelative(2.35f, 2.35f)
                verticalLineTo(9.61f)
                curveToRelative(0f, -0.45f, 0.54f, -0.67f, 0.85f, -0.35f)
                lineToRelative(2.82f, 2.82f)
                curveToRelative(0.2f, 0.2f, 0.2f, 0.51f, 0f, 0.71f)
                lineTo(19.42f, 15f)
                close()
                moveToRelative(-0.25f, -1.45f)
                lineToRelative(1.13f, -1.13f)
                lineToRelative(-1.13f, -1.13f)
                verticalLineToRelative(2.26f)
                close()
                moveToRelative(1.32f, 6.94f)
                arcToRelative(0.996f, 0.996f, 0f, true, true, -1.41f, 1.41f)
                lineToRelative(-3.28f, -3.28f)
                lineToRelative(-0.16f, 0.16f)
                arcToRelative(0.61f, 0.61f, 0f, false, true, -0.85f, 0f)
                arcToRelative(0.61f, 0.61f, 0f, false, true, 0f, -0.85f)
                lineToRelative(0.16f, -0.16f)
                lineTo(11f, 13.83f)
                verticalLineToRelative(3.02f)
                curveToRelative(0f, 2.07f, -1.68f, 4.01f, -3.74f, 4.14f)
                curveTo(4.94f, 21.13f, 3f, 19.29f, 3f, 17f)
                curveToRelative(0f, -2.21f, 1.79f, -4f, 4.01f, -4f)
                curveToRelative(0.73f, 0f, 1.41f, 0.21f, 2f, 0.55f)
                verticalLineToRelative(-1.72f)
                lineTo(2.1f, 4.92f)
                arcToRelative(0.996f, 0.996f, 0f, true, true, 1.41f, -1.41f)
                lineToRelative(16.98f, 16.98f)
                close()
            }
        }.build()
        return _MediaBluetoothOff!!
    }

@Suppress("ObjectPropertyName")
private var _MediaBluetoothOff: ImageVector? = null
