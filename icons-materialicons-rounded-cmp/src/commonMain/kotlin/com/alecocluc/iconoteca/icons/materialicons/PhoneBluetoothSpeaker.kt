package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.PhoneBluetoothSpeaker: ImageVector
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
                moveToRelative(19.23f, 15.26f)
                lineToRelative(-2.54f, -0.29f)
                arcToRelative(1.99f, 1.99f, 0f, false, false, -1.64f, 0.57f)
                lineToRelative(-1.84f, 1.84f)
                arcToRelative(15.045f, 15.045f, 0f, false, true, -6.59f, -6.59f)
                lineToRelative(1.85f, -1.85f)
                curveToRelative(0.43f, -0.43f, 0.64f, -1.03f, 0.57f, -1.64f)
                lineToRelative(-0.29f, -2.52f)
                arcToRelative(2.001f, 2.001f, 0f, false, false, -1.99f, -1.77f)
                horizontalLineTo(5.03f)
                curveToRelative(-1.13f, 0f, -2.07f, 0.94f, -2f, 2.07f)
                curveToRelative(0.53f, 8.54f, 7.36f, 15.36f, 15.89f, 15.89f)
                curveToRelative(1.13f, 0.07f, 2.07f, -0.87f, 2.07f, -2f)
                verticalLineToRelative(-1.73f)
                curveToRelative(0.01f, -1.01f, -0.75f, -1.86f, -1.76f, -1.98f)
                close()
                moveToRelative(-2.44f, -9.25f)
                lineToRelative(-2.45f, 2.45f)
                curveToRelative(-0.2f, 0.2f, -0.2f, 0.52f, 0f, 0.71f)
                curveToRelative(0.2f, 0.2f, 0.52f, 0.2f, 0.71f, 0f)
                lineTo(17f, 7.23f)
                verticalLineToRelative(3.15f)
                arcToRelative(0.512f, 0.512f, 0f, false, false, 0.5f, 0.51f)
                curveToRelative(0.13f, 0f, 0.26f, -0.05f, 0.36f, -0.15f)
                lineToRelative(2.18f, -2.18f)
                curveToRelative(0.2f, -0.2f, 0.2f, -0.52f, 0f, -0.71f)
                lineToRelative(-1.83f, -1.83f)
                lineToRelative(1.83f, -1.83f)
                curveToRelative(0.09f, -0.09f, 0.15f, -0.22f, 0.15f, -0.36f)
                reflectiveCurveToRelative(-0.05f, -0.26f, -0.15f, -0.36f)
                lineToRelative(-2.18f, -2.18f)
                arcToRelative(0.507f, 0.507f, 0f, false, false, -0.55f, -0.11f)
                curveToRelative(-0.19f, 0.08f, -0.31f, 0.26f, -0.31f, 0.46f)
                verticalLineToRelative(3.15f)
                lineToRelative(-1.95f, -1.95f)
                curveToRelative(-0.2f, -0.2f, -0.52f, -0.2f, -0.71f, 0f)
                curveToRelative(-0.2f, 0.2f, -0.2f, 0.52f, 0f, 0.71f)
                lineToRelative(2.45f, 2.46f)
                close()
                moveToRelative(1.22f, -3.15f)
                lineToRelative(0.96f, 0.96f)
                lineToRelative(-0.96f, 0.96f)
                verticalLineTo(2.86f)
                close()
                moveToRelative(0f, 4.37f)
                lineToRelative(0.96f, 0.96f)
                lineToRelative(-0.96f, 0.96f)
                verticalLineTo(7.23f)
                close()
            }
        }.build()
        return _PhoneBluetoothSpeaker!!
    }

@Suppress("ObjectPropertyName")
private var _PhoneBluetoothSpeaker: ImageVector? = null
