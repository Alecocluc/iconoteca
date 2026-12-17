package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DeviceMeetingRoom32: ImageVector
    get() {
        if (_DeviceMeetingRoom32 != null) {
            return _DeviceMeetingRoom32!!
        }
        _DeviceMeetingRoom32 = ImageVector.Builder(
            name = "DeviceMeetingRoom32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.37f, 7.11f)
                arcTo(4.25f, 4.25f, 0f, false, true, 9.47f, 4f)
                horizontalLineToRelative(13.06f)
                curveToRelative(1.91f, 0f, 3.58f, 1.27f, 4.1f, 3.11f)
                lineToRelative(3.22f, 11.6f)
                arcTo(4.18f, 4.18f, 0f, false, true, 25.82f, 24f)
                horizontalLineTo(6.18f)
                arcToRelative(4.18f, 4.18f, 0f, false, true, -4.03f, -5.3f)
                lineTo(5.37f, 7.11f)
                close()
                moveTo(8f, 26f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(16f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineTo(8f)
                close()
            }
        }.build()
        return _DeviceMeetingRoom32!!
    }

@Suppress("ObjectPropertyName")
private var _DeviceMeetingRoom32: ImageVector? = null
