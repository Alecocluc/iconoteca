package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DeviceMeetingRoom48: ImageVector
    get() {
        if (_DeviceMeetingRoom48 != null) {
            return _DeviceMeetingRoom48!!
        }
        _DeviceMeetingRoom48 = ImageVector.Builder(
            name = "DeviceMeetingRoom48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.97f, 10.4f)
                curveToRelative(0.7f, -2.6f, 3.05f, -4.4f, 5.74f, -4.4f)
                horizontalLineToRelative(18.58f)
                curveToRelative(2.7f, 0f, 5.04f, 1.8f, 5.74f, 4.4f)
                lineToRelative(4.76f, 17.77f)
                arcTo(6.22f, 6.22f, 0f, false, true, 37.78f, 36f)
                horizontalLineTo(10.22f)
                arcToRelative(6.22f, 6.22f, 0f, false, true, -6f, -7.83f)
                lineTo(8.96f, 10.4f)
                close()
                moveTo(13.25f, 38f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, 2.5f)
                horizontalLineToRelative(21.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, -2.5f)
                horizontalLineToRelative(-21.5f)
                close()
            }
        }.build()
        return _DeviceMeetingRoom48!!
    }

@Suppress("ObjectPropertyName")
private var _DeviceMeetingRoom48: ImageVector? = null
