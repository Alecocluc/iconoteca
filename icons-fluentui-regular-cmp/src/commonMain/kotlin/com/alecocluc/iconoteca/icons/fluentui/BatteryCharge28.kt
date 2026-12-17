package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.BatteryCharge28: ImageVector
    get() {
        if (_BatteryCharge28 != null) {
            return _BatteryCharge28!!
        }
        _BatteryCharge28 = ImageVector.Builder(
            name = "BatteryCharge28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.4f, 8.5f)
                horizontalLineTo(5.76f)
                curveToRelative(-1.24f, 0f, -2.25f, 1f, -2.25f, 2.25f)
                verticalLineToRelative(6.5f)
                curveToRelative(0f, 1.24f, 1f, 2.25f, 2.25f, 2.25f)
                horizontalLineToRelative(14.5f)
                curveToRelative(1.24f, 0f, 2.25f, -1f, 2.25f, -2.25f)
                verticalLineToRelative(-6.5f)
                curveToRelative(0f, -1.24f, -1f, -2.25f, -2.25f, -2.25f)
                horizontalLineToRelative(-3.16f)
                lineToRelative(0.27f, -0.54f)
                curveToRelative(0.15f, -0.32f, 0.17f, -0.66f, 0.09f, -0.96f)
                horizontalLineToRelative(2.8f)
                arcTo(3.75f, 3.75f, 0f, false, true, 24f, 10.75f)
                verticalLineTo(12f)
                horizontalLineToRelative(1f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(2f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineToRelative(-1f)
                verticalLineToRelative(1.25f)
                arcTo(3.75f, 3.75f, 0f, false, true, 20.25f, 21f)
                horizontalLineTo(5.75f)
                arcTo(3.75f, 3.75f, 0f, false, true, 2f, 17.25f)
                verticalLineToRelative(-6.5f)
                arcTo(3.75f, 3.75f, 0f, false, true, 5.75f, 7f)
                horizontalLineToRelative(4.4f)
                lineToRelative(-0.74f, 1.5f)
                close()
                moveToRelative(3.74f, -5.25f)
                curveToRelative(0.21f, -0.43f, 0.86f, -0.27f, 0.86f, 0.2f)
                verticalLineTo(7f)
                horizontalLineToRelative(2.15f)
                curveToRelative(0.26f, 0f, 0.43f, 0.28f, 0.31f, 0.51f)
                lineToRelative(-3.1f, 6.24f)
                curveToRelative(-0.21f, 0.43f, -0.86f, 0.28f, -0.86f, -0.2f)
                verticalLineTo(10f)
                horizontalLineToRelative(-2.15f)
                arcToRelative(0.35f, 0.35f, 0f, false, true, -0.32f, -0.5f)
                lineToRelative(3.1f, -6.25f)
                close()
            }
        }.build()
        return _BatteryCharge28!!
    }

@Suppress("ObjectPropertyName")
private var _BatteryCharge28: ImageVector? = null
