package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.BatteryPlus: ImageVector
    get() {
        if (_BatteryPlus != null) {
            return _BatteryPlus!!
        }
        _BatteryPlus = ImageVector.Builder(
            name = "BatteryPlus",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(150f, 128f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, 6f)
                horizontalLineTo(122f)
                verticalLineToRelative(22f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                verticalLineTo(134f)
                horizontalLineTo(88f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineToRelative(22f)
                verticalLineTo(100f)
                arcToRelative(6f, 6f, 0f, false, true, 12f, 0f)
                verticalLineToRelative(22f)
                horizontalLineToRelative(22f)
                arcTo(6f, 6f, 0f, false, true, 150f, 128f)
                close()
                moveToRelative(72f, -48f)
                verticalLineToRelative(96f)
                arcToRelative(22f, 22f, 0f, false, true, -22f, 22f)
                horizontalLineTo(32f)
                arcToRelative(22f, 22f, 0f, false, true, -22f, -22f)
                verticalLineTo(80f)
                arcTo(22f, 22f, 0f, false, true, 32f, 58f)
                horizontalLineTo(200f)
                arcTo(22f, 22f, 0f, false, true, 222f, 80f)
                close()
                moveToRelative(-12f, 0f)
                arcToRelative(10f, 10f, 0f, false, false, -10f, -10f)
                horizontalLineTo(32f)
                arcTo(10f, 10f, 0f, false, false, 22f, 80f)
                verticalLineToRelative(96f)
                arcToRelative(10f, 10f, 0f, false, false, 10f, 10f)
                horizontalLineTo(200f)
                arcToRelative(10f, 10f, 0f, false, false, 10f, -10f)
                close()
                moveToRelative(38f, 10f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, 6f)
                verticalLineToRelative(64f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(96f)
                arcTo(6f, 6f, 0f, false, false, 248f, 90f)
                close()
            }
        }.build()
        return _BatteryPlus!!
    }

@Suppress("ObjectPropertyName")
private var _BatteryPlus: ImageVector? = null
