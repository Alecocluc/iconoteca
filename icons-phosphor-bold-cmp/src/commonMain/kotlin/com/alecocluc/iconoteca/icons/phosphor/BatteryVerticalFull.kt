package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.BatteryVerticalFull: ImageVector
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
            ) {
                moveTo(92f, 12f)
                arcTo(12f, 12f, 0f, false, true, 104f, 0f)
                horizontalLineToRelative(48f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, 24f)
                horizontalLineTo(104f)
                arcTo(12f, 12f, 0f, false, true, 92f, 12f)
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
                moveTo(156f, 72f)
                horizontalLineTo(100f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineToRelative(56f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                close()
                moveToRelative(0f, 40f)
                horizontalLineTo(100f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineToRelative(56f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                close()
                moveToRelative(0f, 40f)
                horizontalLineTo(100f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineToRelative(56f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                close()
                moveToRelative(0f, 40f)
                horizontalLineTo(100f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineToRelative(56f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                close()
            }
        }.build()
        return _BatteryVerticalFull!!
    }

@Suppress("ObjectPropertyName")
private var _BatteryVerticalFull: ImageVector? = null
