package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.BatteryVerticalFull: ImageVector
    get() {
        if (_BatteryVerticalFull != null) {
            return _BatteryVerticalFull!!
        }
        _BatteryVerticalFull = ImageVector.Builder(
            name = "BatteryVerticalFull",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(192f, 56f)
                verticalLineTo(224f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, 16f)
                horizontalLineTo(80f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, -16f)
                verticalLineTo(56f)
                arcTo(16f, 16f, 0f, false, true, 80f, 40f)
                horizontalLineToRelative(96f)
                arcTo(16f, 16f, 0f, false, true, 192f, 56f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(88f, 8f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineToRelative(64f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                horizontalLineTo(96f)
                arcTo(8f, 8f, 0f, false, true, 88f, 8f)
                close()
                moveTo(200f, 56f)
                verticalLineTo(224f)
                arcToRelative(24f, 24f, 0f, false, true, -24f, 24f)
                horizontalLineTo(80f)
                arcToRelative(24f, 24f, 0f, false, true, -24f, -24f)
                verticalLineTo(56f)
                arcTo(24f, 24f, 0f, false, true, 80f, 32f)
                horizontalLineToRelative(96f)
                arcTo(24f, 24f, 0f, false, true, 200f, 56f)
                close()
                moveToRelative(-16f, 0f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, -8f)
                horizontalLineTo(80f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineTo(224f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, 8f)
                horizontalLineToRelative(96f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                close()
                moveTo(160f, 72f)
                horizontalLineTo(96f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineToRelative(64f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                close()
                moveToRelative(0f, 40f)
                horizontalLineTo(96f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineToRelative(64f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                close()
                moveToRelative(0f, 40f)
                horizontalLineTo(96f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineToRelative(64f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                close()
                moveToRelative(0f, 40f)
                horizontalLineTo(96f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineToRelative(64f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                close()
            }
        }.build()
        return _BatteryVerticalFull!!
    }

@Suppress("ObjectPropertyName")
private var _BatteryVerticalFull: ImageVector? = null
