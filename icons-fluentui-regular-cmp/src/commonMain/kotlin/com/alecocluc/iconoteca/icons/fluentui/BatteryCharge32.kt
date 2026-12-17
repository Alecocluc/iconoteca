package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.BatteryCharge32: ImageVector
    get() {
        if (_BatteryCharge32 != null) {
            return _BatteryCharge32!!
        }
        _BatteryCharge32 = ImageVector.Builder(
            name = "BatteryCharge32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.16f, 9.75f)
                curveToRelative(-0.04f, 0.08f, -0.08f, 0.17f, -0.1f, 0.25f)
                horizontalLineTo(6.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 4f, 12.5f)
                verticalLineToRelative(7f)
                arcTo(2.5f, 2.5f, 0f, false, false, 6.5f, 22f)
                horizontalLineToRelative(17f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineToRelative(-7f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -2.5f, -2.5f)
                horizontalLineToRelative(-4.03f)
                lineToRelative(0.38f, -0.75f)
                curveToRelative(0.2f, -0.41f, 0.24f, -0.85f, 0.15f, -1.25f)
                horizontalLineToRelative(3.5f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 4.5f, 4.5f)
                verticalLineToRelative(0.5f)
                horizontalLineToRelative(0.5f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(3f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineTo(28f)
                verticalLineToRelative(0.5f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -4.5f, 4.5f)
                horizontalLineToRelative(-17f)
                arcTo(4.5f, 4.5f, 0f, false, true, 2f, 19.5f)
                verticalLineToRelative(-7f)
                arcTo(4.5f, 4.5f, 0f, false, true, 6.5f, 8f)
                horizontalLineToRelative(4.53f)
                lineToRelative(-0.87f, 1.75f)
                close()
                moveToRelative(4.9f, -6.47f)
                curveToRelative(0.23f, -0.48f, 0.94f, -0.31f, 0.94f, 0.22f)
                verticalLineTo(8f)
                horizontalLineToRelative(2.14f)
                curveToRelative(0.3f, 0f, 0.5f, 0.32f, 0.36f, 0.58f)
                lineToRelative(-3.55f, 7.15f)
                curveToRelative(-0.24f, 0.47f, -0.95f, 0.3f, -0.95f, -0.23f)
                verticalLineTo(11f)
                horizontalLineToRelative(-2.14f)
                arcToRelative(0.4f, 0.4f, 0f, false, true, -0.36f, -0.58f)
                lineToRelative(3.55f, -7.14f)
                close()
            }
        }.build()
        return _BatteryCharge32!!
    }

@Suppress("ObjectPropertyName")
private var _BatteryCharge32: ImageVector? = null
