package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Regular.BatteryWarningVertical: ImageVector
    get() {
        if (_BatteryWarningVertical != null) {
            return _BatteryWarningVertical!!
        }
        _BatteryWarningVertical = ImageVector.Builder(
            name = "BatteryWarningVertical",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(120f, 136f)
                verticalLineTo(96f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                verticalLineToRelative(40f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                close()
                moveToRelative(8f, 24f)
                arcToRelative(12f, 12f, 0f, true, false, 12f, 12f)
                arcTo(12f, 12f, 0f, false, false, 128f, 160f)
                close()
                moveTo(96f, 16f)
                horizontalLineToRelative(64f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                horizontalLineTo(96f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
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
            }
        }.build()
        return _BatteryWarningVertical!!
    }

@Suppress("ObjectPropertyName")
private var _BatteryWarningVertical: ImageVector? = null
