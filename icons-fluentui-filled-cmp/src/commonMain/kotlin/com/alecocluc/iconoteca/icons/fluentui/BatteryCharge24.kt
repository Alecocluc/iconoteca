package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.BatteryCharge24: ImageVector
    get() {
        if (_BatteryCharge24 != null) {
            return _BatteryCharge24!!
        }
        _BatteryCharge24 = ImageVector.Builder(
            name = "BatteryCharge24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.64f, 7.12f)
                arcTo(1.3f, 1.3f, 0f, false, false, 8.8f, 9f)
                horizontalLineTo(10f)
                verticalLineToRelative(2.6f)
                curveToRelative(0f, 1.48f, 1.98f, 1.95f, 2.65f, 0.63f)
                lineToRelative(2.7f, -5.34f)
                lineToRelative(0.08f, -0.16f)
                curveToRelative(0.08f, -0.25f, 0.09f, -0.5f, 0.03f, -0.73f)
                horizontalLineTo(17f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, 3f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(1f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(2f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineToRelative(-1f)
                verticalLineToRelative(1f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, 3f)
                horizontalLineTo(5f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, -3f)
                verticalLineTo(9f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, -3f)
                horizontalLineToRelative(3.2f)
                lineToRelative(-0.56f, 1.12f)
                close()
                moveToRelative(3.6f, -4.9f)
                curveToRelative(0.2f, -0.37f, 0.76f, -0.24f, 0.76f, 0.18f)
                verticalLineTo(6f)
                horizontalLineToRelative(2.2f)
                arcToRelative(0.3f, 0.3f, 0f, false, true, 0.27f, 0.44f)
                lineToRelative(-2.71f, 5.34f)
                curveToRelative(-0.2f, 0.38f, -0.76f, 0.24f, -0.76f, -0.18f)
                verticalLineTo(8f)
                horizontalLineTo(8.8f)
                arcToRelative(0.3f, 0.3f, 0f, false, true, -0.27f, -0.43f)
                lineToRelative(2.71f, -5.35f)
                close()
            }
        }.build()
        return _BatteryCharge24!!
    }

@Suppress("ObjectPropertyName")
private var _BatteryCharge24: ImageVector? = null
