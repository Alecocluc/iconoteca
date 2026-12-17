package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.SerialPortOff24: ImageVector
    get() {
        if (_SerialPortOff24 != null) {
            return _SerialPortOff24!!
        }
        _SerialPortOff24 = ImageVector.Builder(
            name = "SerialPortOff24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.22f, 2.22f)
                curveToRelative(0.3f, -0.3f, 0.77f, -0.3f, 1.06f, 0f)
                lineToRelative(18.5f, 18.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.06f, 1.06f)
                lineTo(15.94f, 17f)
                horizontalLineTo(5.98f)
                arcTo(2.75f, 2.75f, 0f, false, true, 3.3f, 14.9f)
                lineToRelative(-1.07f, -4.5f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, 2.68f, -3.4f)
                horizontalLineToRelative(1.03f)
                lineTo(2.22f, 3.29f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.06f)
                close()
                moveTo(19.09f, 7f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, 2.68f, 3.39f)
                lineToRelative(-1.08f, 4.5f)
                curveToRelative(-0.15f, 0.65f, -0.53f, 1.2f, -1.04f, 1.57f)
                lineToRelative(-4.99f, -4.98f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -0.9f, -0.9f)
                lineTo(10.19f, 7f)
                horizontalLineToRelative(8.91f)
                close()
                moveTo(8.25f, 12.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0f, 1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                close()
                moveToRelative(2.5f, 0f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0f, 1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                close()
                moveTo(7f, 10f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0f, 1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                close()
                moveToRelative(2.07f, 0.13f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.05f, 1.05f)
                lineToRelative(-1.05f, -1.05f)
                close()
                moveTo(17f, 10f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0f, 1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                close()
            }
        }.build()
        return _SerialPortOff24!!
    }

@Suppress("ObjectPropertyName")
private var _SerialPortOff24: ImageVector? = null
