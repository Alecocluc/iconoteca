package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.BatteryPlusVertical: ImageVector
    get() {
        if (_BatteryPlusVertical != null) {
            return _BatteryPlusVertical!!
        }
        _BatteryPlusVertical = ImageVector.Builder(
            name = "BatteryPlusVertical",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(90f, 8f)
                arcToRelative(6f, 6f, 0f, false, true, 6f, -6f)
                horizontalLineToRelative(64f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, 12f)
                horizontalLineTo(96f)
                arcTo(6f, 6f, 0f, false, true, 90f, 8f)
                close()
                moveTo(198f, 56f)
                verticalLineTo(224f)
                arcToRelative(22f, 22f, 0f, false, true, -22f, 22f)
                horizontalLineTo(80f)
                arcToRelative(22f, 22f, 0f, false, true, -22f, -22f)
                verticalLineTo(56f)
                arcTo(22f, 22f, 0f, false, true, 80f, 34f)
                horizontalLineToRelative(96f)
                arcTo(22f, 22f, 0f, false, true, 198f, 56f)
                close()
                moveToRelative(-12f, 0f)
                arcToRelative(10f, 10f, 0f, false, false, -10f, -10f)
                horizontalLineTo(80f)
                arcTo(10f, 10f, 0f, false, false, 70f, 56f)
                verticalLineTo(224f)
                arcToRelative(10f, 10f, 0f, false, false, 10f, 10f)
                horizontalLineToRelative(96f)
                arcToRelative(10f, 10f, 0f, false, false, 10f, -10f)
                close()
                moveToRelative(-30f, 78f)
                horizontalLineTo(134f)
                verticalLineTo(112f)
                arcToRelative(6f, 6f, 0f, false, false, -12f, 0f)
                verticalLineToRelative(22f)
                horizontalLineTo(100f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineToRelative(22f)
                verticalLineToRelative(22f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(146f)
                horizontalLineToRelative(22f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                close()
            }
        }.build()
        return _BatteryPlusVertical!!
    }

@Suppress("ObjectPropertyName")
private var _BatteryPlusVertical: ImageVector? = null
