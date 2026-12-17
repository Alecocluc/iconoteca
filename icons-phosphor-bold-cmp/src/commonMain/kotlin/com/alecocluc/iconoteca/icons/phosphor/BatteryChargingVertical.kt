package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.BatteryChargingVertical: ImageVector
    get() {
        if (_BatteryChargingVertical != null) {
            return _BatteryChargingVertical!!
        }
        _BatteryChargingVertical = ImageVector.Builder(
            name = "BatteryChargingVertical",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(154.21f, 133.69f)
                arcToRelative(12f, 12f, 0f, false, true, 0.52f, 11.68f)
                lineToRelative(-16f, 32f)
                arcToRelative(12f, 12f, 0f, true, true, -21.46f, -10.74f)
                lineTo(124.58f, 152f)
                horizontalLineTo(112f)
                arcToRelative(12f, 12f, 0f, false, true, -10.73f, -17.37f)
                lineToRelative(16f, -32f)
                arcToRelative(12f, 12f, 0f, true, true, 21.46f, 10.74f)
                lineTo(131.42f, 128f)
                horizontalLineTo(144f)
                arcTo(12f, 12f, 0f, false, true, 154.21f, 133.69f)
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
        return _BatteryChargingVertical!!
    }

@Suppress("ObjectPropertyName")
private var _BatteryChargingVertical: ImageVector? = null
