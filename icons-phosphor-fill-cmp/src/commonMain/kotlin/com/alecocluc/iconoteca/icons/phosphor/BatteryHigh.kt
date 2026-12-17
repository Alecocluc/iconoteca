package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.BatteryHigh: ImageVector
    get() {
        if (_BatteryHigh != null) {
            return _BatteryHigh!!
        }
        _BatteryHigh = ImageVector.Builder(
            name = "BatteryHigh",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(152f, 96f)
                verticalLineToRelative(64f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(48f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                verticalLineTo(96f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineToRelative(96f)
                arcTo(8f, 8f, 0f, false, true, 152f, 96f)
                close()
                moveToRelative(72f, -16f)
                verticalLineToRelative(96f)
                arcToRelative(24f, 24f, 0f, false, true, -24f, 24f)
                horizontalLineTo(32f)
                arcTo(24f, 24f, 0f, false, true, 8f, 176f)
                verticalLineTo(80f)
                arcTo(24f, 24f, 0f, false, true, 32f, 56f)
                horizontalLineTo(200f)
                arcTo(24f, 24f, 0f, false, true, 224f, 80f)
                close()
                moveToRelative(-16f, 0f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, -8f)
                horizontalLineTo(32f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineToRelative(96f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, 8f)
                horizontalLineTo(200f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                close()
                moveToRelative(40f, 8f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineToRelative(64f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(96f)
                arcTo(8f, 8f, 0f, false, false, 248f, 88f)
                close()
            }
        }.build()
        return _BatteryHigh!!
    }

@Suppress("ObjectPropertyName")
private var _BatteryHigh: ImageVector? = null
