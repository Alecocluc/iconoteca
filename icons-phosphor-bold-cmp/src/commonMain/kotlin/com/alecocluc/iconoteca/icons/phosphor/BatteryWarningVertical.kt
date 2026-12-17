package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.BatteryWarningVertical: ImageVector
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
                moveTo(116f, 136f)
                verticalLineTo(100f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                verticalLineToRelative(36f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                close()
                moveToRelative(12f, 24f)
                arcToRelative(16f, 16f, 0f, true, false, 16f, 16f)
                arcTo(16f, 16f, 0f, false, false, 128f, 160f)
                close()
                moveTo(104f, 24f)
                horizontalLineToRelative(48f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                horizontalLineTo(104f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                close()
                moveTo(204f, 60f)
                verticalLineTo(228f)
                arcToRelative(28f, 28f, 0f, false, true, -28f, 28f)
                horizontalLineTo(80f)
                arcToRelative(28f, 28f, 0f, false, true, -28f, -28f)
                verticalLineTo(60f)
                arcTo(28f, 28f, 0f, false, true, 80f, 32f)
                horizontalLineToRelative(96f)
                arcTo(28f, 28f, 0f, false, true, 204f, 60f)
                close()
                moveToRelative(-24f, 0f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, -4f)
                horizontalLineTo(80f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineTo(228f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, 4f)
                horizontalLineToRelative(96f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, -4f)
                close()
            }
        }.build()
        return _BatteryWarningVertical!!
    }

@Suppress("ObjectPropertyName")
private var _BatteryWarningVertical: ImageVector? = null
