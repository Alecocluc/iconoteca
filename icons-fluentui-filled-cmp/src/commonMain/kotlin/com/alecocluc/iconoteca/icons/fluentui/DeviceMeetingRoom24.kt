package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DeviceMeetingRoom24: ImageVector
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
                moveTo(4.1f, 5.35f)
                arcTo(3.06f, 3.06f, 0f, false, true, 7.06f, 3f)
                horizontalLineToRelative(9.86f)
                curveToRelative(1.41f, 0f, 2.65f, 0.97f, 2.98f, 2.35f)
                lineToRelative(1.99f, 8.27f)
                arcTo(3.55f, 3.55f, 0f, false, true, 18.45f, 18f)
                horizontalLineTo(5.55f)
                arcToRelative(3.55f, 3.55f, 0f, false, true, -3.45f, -4.38f)
                lineToRelative(2f, -8.27f)
                close()
                moveTo(6.74f, 19f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0f, 1.5f)
                horizontalLineToRelative(10.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0f, -1.5f)
                horizontalLineTo(6.75f)
                close()
            }
        }.build()
        return _DeviceMeetingRoom24!!
    }

@Suppress("ObjectPropertyName")
private var _DeviceMeetingRoom24: ImageVector? = null
