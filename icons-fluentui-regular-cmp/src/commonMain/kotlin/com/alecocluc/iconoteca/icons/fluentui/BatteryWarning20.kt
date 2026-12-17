package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.BatteryWarning20: ImageVector
    get() {
        if (_BatteryWarning20 != null) {
            return _BatteryWarning20!!
        }
        _BatteryWarning20 = ImageVector.Builder(
            name = "BatteryWarning20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.6f, 9.55f)
                arcToRelative(1f, 1f, 0f, false, true, 1.8f, 0f)
                lineToRelative(3.5f, 7f)
                arcTo(1f, 1f, 0f, false, true, 8f, 18f)
                horizontalLineTo(1f)
                arcToRelative(1f, 1f, 0f, false, true, -0.9f, -1.45f)
                lineToRelative(3.5f, -7f)
                close()
                moveTo(4.5f, 16f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, 1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                close()
                moveTo(16f, 5f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, 3f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(2f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, 3f)
                horizontalLineTo(9.24f)
                lineToRelative(-0.5f, -1f)
                horizontalLineTo(16f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineTo(8f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(3f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(4f)
                curveToRelative(0f, 0.15f, 0.02f, 0.3f, 0.05f, 0.44f)
                lineTo(0.47f, 13.6f)
                arcTo(2.98f, 2.98f, 0f, false, true, 0f, 12f)
                verticalLineTo(8f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, -3f)
                horizontalLineToRelative(13f)
                close()
                moveTo(4.5f, 11f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 1f, 0f)
                verticalLineToRelative(-3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                close()
            }
        }.build()
        return _BatteryWarning20!!
    }

@Suppress("ObjectPropertyName")
private var _BatteryWarning20: ImageVector? = null
