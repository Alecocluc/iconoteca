package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.PhoneBluetoothSpeaker: ImageVector
    get() {
        if (_PhoneBluetoothSpeaker != null) {
            return _PhoneBluetoothSpeaker!!
        }
        _PhoneBluetoothSpeaker = ImageVector.Builder(
            name = "PhoneBluetoothSpeaker",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.71f, 9.5f)
                lineTo(17f, 7.21f)
                verticalLineTo(11f)
                horizontalLineToRelative(0.5f)
                lineToRelative(2.85f, -2.85f)
                lineTo(18.21f, 6f)
                lineToRelative(2.15f, -2.15f)
                lineTo(17.5f, 1f)
                horizontalLineTo(17f)
                verticalLineToRelative(3.79f)
                lineTo(14.71f, 2.5f)
                lineToRelative(-0.71f, 0.71f)
                lineTo(16.79f, 6f)
                lineTo(14f, 8.79f)
                lineToRelative(0.71f, 0.71f)
                close()
                moveTo(18f, 2.91f)
                lineToRelative(0.94f, 0.94f)
                lineToRelative(-0.94f, 0.94f)
                verticalLineTo(2.91f)
                close()
                moveToRelative(0f, 4.3f)
                lineToRelative(0.94f, 0.94f)
                lineToRelative(-0.94f, 0.94f)
                verticalLineTo(7.21f)
                close()
                moveToRelative(2f, 8.29f)
                curveToRelative(-1.25f, 0f, -2.45f, -0.2f, -3.57f, -0.57f)
                arcToRelative(1.02f, 1.02f, 0f, false, false, -1.02f, 0.24f)
                lineToRelative(-2.2f, 2.2f)
                arcToRelative(15.045f, 15.045f, 0f, false, true, -6.59f, -6.59f)
                lineToRelative(2.2f, -2.21f)
                arcToRelative(0.96f, 0.96f, 0f, false, false, 0.25f, -1f)
                arcTo(11.36f, 11.36f, 0f, false, true, 8.5f, 4f)
                curveToRelative(0f, -0.55f, -0.45f, -1f, -1f, -1f)
                horizontalLineTo(4f)
                curveToRelative(-0.55f, 0f, -1f, 0.45f, -1f, 1f)
                curveToRelative(0f, 9.39f, 7.61f, 17f, 17f, 17f)
                curveToRelative(0.55f, 0f, 1f, -0.45f, 1f, -1f)
                verticalLineToRelative(-3.5f)
                curveToRelative(0f, -0.55f, -0.45f, -1f, -1f, -1f)
                close()
            }
        }.build()
        return _PhoneBluetoothSpeaker!!
    }

@Suppress("ObjectPropertyName")
private var _PhoneBluetoothSpeaker: ImageVector? = null
