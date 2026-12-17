package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DeviceMeetingRoom24: ImageVector
    get() {
        if (_DeviceMeetingRoom24 != null) {
            return _DeviceMeetingRoom24!!
        }
        _DeviceMeetingRoom24 = ImageVector.Builder(
            name = "DeviceMeetingRoom24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.07f, 3f)
                curveToRelative(-1.42f, 0f, -2.65f, 0.97f, -2.98f, 2.35f)
                lineTo(2.1f, 13.62f)
                arcTo(3.55f, 3.55f, 0f, false, false, 5.55f, 18f)
                horizontalLineToRelative(12.9f)
                curveToRelative(2.29f, 0f, 3.98f, -2.15f, 3.44f, -4.38f)
                lineTo(19.9f, 5.35f)
                arcTo(3.06f, 3.06f, 0f, false, false, 16.93f, 3f)
                horizontalLineTo(7.07f)
                close()
                moveTo(5.55f, 5.7f)
                curveToRelative(0.17f, -0.7f, 0.8f, -1.2f, 1.52f, -1.2f)
                horizontalLineToRelative(9.86f)
                curveToRelative(0.72f, 0f, 1.35f, 0.5f, 1.51f, 1.2f)
                lineToRelative(2f, 8.27f)
                arcToRelative(2.05f, 2.05f, 0f, false, true, -2f, 2.53f)
                horizontalLineTo(5.55f)
                arcToRelative(2.05f, 2.05f, 0f, false, true, -2f, -2.53f)
                lineToRelative(2f, -8.27f)
                close()
                moveTo(6.75f, 19f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(10.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineTo(6.75f)
                close()
            }
        }.build()
        return _DeviceMeetingRoom24!!
    }

@Suppress("ObjectPropertyName")
private var _DeviceMeetingRoom24: ImageVector? = null
