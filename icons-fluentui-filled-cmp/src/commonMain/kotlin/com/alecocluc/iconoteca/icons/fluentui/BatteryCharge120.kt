package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.BatteryCharge120: ImageVector
    get() {
        if (_BatteryCharge120 != null) {
            return _BatteryCharge120!!
        }
        _BatteryCharge120 = ImageVector.Builder(
            name = "BatteryCharge120",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.23f, 6.18f)
                curveTo(5.81f, 7f, 6.42f, 8f, 7.35f, 8f)
                horizontalLineTo(8f)
                verticalLineToRelative(1.67f)
                curveToRelative(0f, 1.4f, 1.88f, 1.85f, 2.52f, 0.6f)
                lineToRelative(2.25f, -4.45f)
                curveToRelative(0.13f, -0.27f, 0.16f, -0.56f, 0.1f, -0.82f)
                horizontalLineTo(16f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, 3f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(2f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                verticalLineToRelative(0.15f)
                arcTo(3f, 3f, 0f, false, true, 16f, 15f)
                horizontalLineTo(3f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, -3f)
                verticalLineTo(8f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, -3f)
                horizontalLineToRelative(3.83f)
                lineToRelative(-0.6f, 1.18f)
                close()
                moveTo(2.75f, 7f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(4.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineToRelative(-4.5f)
                arcTo(0.75f, 0.75f, 0f, false, false, 2.75f, 7f)
                close()
                moveToRelative(6.62f, -4.82f)
                curveToRelative(0.16f, -0.3f, 0.63f, -0.2f, 0.63f, 0.15f)
                verticalLineTo(5f)
                horizontalLineToRelative(1.64f)
                curveToRelative(0.2f, 0f, 0.32f, 0.2f, 0.23f, 0.37f)
                lineTo(9.62f, 9.82f)
                curveToRelative(-0.15f, 0.3f, -0.62f, 0.2f, -0.62f, -0.15f)
                verticalLineTo(7f)
                horizontalLineTo(7.35f)
                arcToRelative(0.26f, 0.26f, 0f, false, true, -0.22f, -0.37f)
                lineToRelative(2.24f, -4.45f)
                close()
            }
        }.build()
        return _BatteryCharge120!!
    }

@Suppress("ObjectPropertyName")
private var _BatteryCharge120: ImageVector? = null
