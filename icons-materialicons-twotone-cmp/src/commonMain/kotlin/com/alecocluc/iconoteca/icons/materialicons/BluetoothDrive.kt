package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.BluetoothDrive: ImageVector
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
                fillAlpha = 0.3f,
            ) {
                moveTo(4f, 17f)
                horizontalLineToRelative(14f)
                verticalLineToRelative(-5f)
                horizontalLineTo(4f)
                verticalLineToRelative(5f)
                close()
                moveToRelative(11.5f, -4f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                reflectiveCurveToRelative(-0.67f, 1.5f, -1.5f, 1.5f)
                reflectiveCurveToRelative(-1.5f, -0.67f, -1.5f, -1.5f)
                reflectiveCurveToRelative(0.67f, -1.5f, 1.5f, -1.5f)
                close()
                moveToRelative(-9f, 0f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                reflectiveCurveTo(7.33f, 16f, 6.5f, 16f)
                reflectiveCurveTo(5f, 15.33f, 5f, 14.5f)
                reflectiveCurveTo(5.67f, 13f, 6.5f, 13f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18f, 17f)
                horizontalLineTo(4f)
                verticalLineToRelative(-5f)
                horizontalLineToRelative(13f)
                curveToRelative(-1.1f, 0f, -2f, -0.9f, -2f, -2f)
                horizontalLineTo(4.81f)
                lineToRelative(1.04f, -3f)
                horizontalLineTo(15f)
                verticalLineTo(5f)
                horizontalLineTo(5.5f)
                curveToRelative(-0.66f, 0f, -1.21f, 0.42f, -1.42f, 1.01f)
                lineTo(2f, 12f)
                verticalLineToRelative(8f)
                curveToRelative(0f, 0.55f, 0.45f, 1f, 1f, 1f)
                horizontalLineToRelative(1f)
                curveToRelative(0.55f, 0f, 1f, -0.45f, 1f, -1f)
                verticalLineToRelative(-1f)
                horizontalLineToRelative(12f)
                verticalLineToRelative(1f)
                curveToRelative(0f, 0.55f, 0.45f, 1f, 1f, 1f)
                horizontalLineToRelative(1f)
                curveToRelative(0.55f, 0f, 1f, -0.45f, 1f, -1f)
                verticalLineToRelative(-8f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(5f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5f, 14.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 3f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, -3f, 0f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14f, 14.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 3f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, -3f, 0f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(22f, 3.85f)
                lineTo(19.15f, 1f)
                horizontalLineToRelative(-0.5f)
                verticalLineToRelative(3.79f)
                lineToRelative(-2.3f, -2.29f)
                lineToRelative(-0.7f, 0.7f)
                lineTo(18.44f, 6f)
                lineToRelative(-2.79f, 2.79f)
                lineToRelative(0.7f, 0.71f)
                lineToRelative(2.3f, -2.3f)
                verticalLineTo(11f)
                horizontalLineToRelative(0.5f)
                lineTo(22f, 8.14f)
                lineTo(19.85f, 6f)
                lineTo(22f, 3.85f)
                close()
                moveToRelative(-2.35f, -0.94f)
                lineToRelative(0.94f, 0.94f)
                lineToRelative(-0.94f, 0.94f)
                verticalLineTo(2.91f)
                close()
                moveToRelative(0.94f, 5.23f)
                lineToRelative(-0.94f, 0.94f)
                verticalLineTo(7.2f)
                lineToRelative(0.94f, 0.94f)
                close()
            }
        }.build()
        return _BluetoothDrive!!
    }

@Suppress("ObjectPropertyName")
private var _BluetoothDrive: ImageVector? = null
