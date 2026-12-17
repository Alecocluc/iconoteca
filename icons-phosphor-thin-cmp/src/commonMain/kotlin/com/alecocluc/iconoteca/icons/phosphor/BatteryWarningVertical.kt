package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.BatteryWarningVertical: ImageVector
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
                moveTo(124f, 136f)
                verticalLineTo(96f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                verticalLineToRelative(40f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                close()
                moveToRelative(4f, 28f)
                arcToRelative(8f, 8f, 0f, true, false, 8f, 8f)
                arcTo(8f, 8f, 0f, false, false, 128f, 164f)
                close()
                moveTo(96f, 12f)
                horizontalLineToRelative(64f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                horizontalLineTo(96f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                close()
                moveTo(196f, 56f)
                verticalLineTo(224f)
                arcToRelative(20f, 20f, 0f, false, true, -20f, 20f)
                horizontalLineTo(80f)
                arcToRelative(20f, 20f, 0f, false, true, -20f, -20f)
                verticalLineTo(56f)
                arcTo(20f, 20f, 0f, false, true, 80f, 36f)
                horizontalLineToRelative(96f)
                arcTo(20f, 20f, 0f, false, true, 196f, 56f)
                close()
                moveToRelative(-8f, 0f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, -12f)
                horizontalLineTo(80f)
                arcTo(12f, 12f, 0f, false, false, 68f, 56f)
                verticalLineTo(224f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineToRelative(96f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                close()
            }
        }.build()
        return _BatteryWarningVertical!!
    }

@Suppress("ObjectPropertyName")
private var _BatteryWarningVertical: ImageVector? = null
