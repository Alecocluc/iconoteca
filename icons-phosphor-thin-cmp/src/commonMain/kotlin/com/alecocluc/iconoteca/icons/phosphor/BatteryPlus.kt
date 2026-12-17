package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.BatteryPlus: ImageVector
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
                moveTo(148f, 128f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(120f)
                verticalLineToRelative(24f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                verticalLineTo(132f)
                horizontalLineTo(88f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                horizontalLineToRelative(24f)
                verticalLineTo(100f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                verticalLineToRelative(24f)
                horizontalLineToRelative(24f)
                arcTo(4f, 4f, 0f, false, true, 148f, 128f)
                close()
                moveToRelative(72f, -48f)
                verticalLineToRelative(96f)
                arcToRelative(20f, 20f, 0f, false, true, -20f, 20f)
                horizontalLineTo(32f)
                arcToRelative(20f, 20f, 0f, false, true, -20f, -20f)
                verticalLineTo(80f)
                arcTo(20f, 20f, 0f, false, true, 32f, 60f)
                horizontalLineTo(200f)
                arcTo(20f, 20f, 0f, false, true, 220f, 80f)
                close()
                moveToRelative(-8f, 0f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, -12f)
                horizontalLineTo(32f)
                arcTo(12f, 12f, 0f, false, false, 20f, 80f)
                verticalLineToRelative(96f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineTo(200f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                close()
                moveToRelative(36f, 12f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineToRelative(64f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(96f)
                arcTo(4f, 4f, 0f, false, false, 248f, 92f)
                close()
            }
        }.build()
        return _BatteryPlus!!
    }

@Suppress("ObjectPropertyName")
private var _BatteryPlus: ImageVector? = null
