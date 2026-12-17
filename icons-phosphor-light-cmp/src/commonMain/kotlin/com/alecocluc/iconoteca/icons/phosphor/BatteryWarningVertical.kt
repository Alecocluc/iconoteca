package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.BatteryWarningVertical: ImageVector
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
                moveTo(122f, 136f)
                verticalLineTo(96f)
                arcToRelative(6f, 6f, 0f, false, true, 12f, 0f)
                verticalLineToRelative(40f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                close()
                moveToRelative(6f, 26f)
                arcToRelative(10f, 10f, 0f, true, false, 10f, 10f)
                arcTo(10f, 10f, 0f, false, false, 128f, 162f)
                close()
                moveTo(96f, 14f)
                horizontalLineToRelative(64f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                horizontalLineTo(96f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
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
            }
        }.build()
        return _BatteryWarningVertical!!
    }

@Suppress("ObjectPropertyName")
private var _BatteryWarningVertical: ImageVector? = null
