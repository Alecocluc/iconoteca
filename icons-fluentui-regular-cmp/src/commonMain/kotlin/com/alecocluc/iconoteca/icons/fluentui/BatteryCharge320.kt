package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.BatteryCharge320: ImageVector
    get() {
        if (_BatteryCharge320 != null) {
            return _BatteryCharge320!!
        }
        _BatteryCharge320 = ImageVector.Builder(
            name = "BatteryCharge320",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.32f, 6f)
                horizontalLineTo(3f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(4f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(13f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineTo(8f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineToRelative(-3.33f)
                lineToRelative(0.1f, -0.18f)
                curveToRelative(0.13f, -0.27f, 0.16f, -0.56f, 0.1f, -0.82f)
                horizontalLineTo(16f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, 3f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(2f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, 3f)
                horizontalLineTo(3f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, -3f)
                verticalLineTo(8f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, -3f)
                horizontalLineToRelative(3.83f)
                lineToRelative(-0.5f, 1f)
                close()
                moveTo(5.5f, 7f)
                arcToRelative(1f, 1f, 0f, false, true, 0.76f, 0.35f)
                lineToRelative(0.13f, 0.2f)
                arcTo(1f, 1f, 0f, false, true, 6.5f, 8f)
                verticalLineToRelative(4f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineTo(3f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineTo(8f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(2.5f)
                close()
                moveToRelative(3.87f, -4.82f)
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
        return _BatteryCharge320!!
    }

@Suppress("ObjectPropertyName")
private var _BatteryCharge320: ImageVector? = null
