package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.ClockCountdown: ImageVector
    get() {
        if (_ClockCountdown != null) {
            return _ClockCountdown!!
        }
        _ClockCountdown = ImageVector.Builder(
            name = "ClockCountdown",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(208f, 96f)
                arcToRelative(12f, 12f, 0f, true, true, 12f, 12f)
                arcTo(12f, 12f, 0f, false, true, 208f, 96f)
                close()
                moveTo(196f, 72f)
                arcToRelative(12f, 12f, 0f, true, false, -12f, -12f)
                arcTo(12f, 12f, 0f, false, false, 196f, 72f)
                close()
                moveToRelative(28.66f, 56f)
                arcToRelative(8f, 8f, 0f, false, false, -8.63f, 7.31f)
                arcTo(88.12f, 88.12f, 0f, true, true, 120.66f, 40f)
                arcTo(8f, 8f, 0f, false, false, 119.34f, 24f)
                arcTo(104.12f, 104.12f, 0f, true, false, 232f, 136.66f)
                arcTo(8f, 8f, 0f, false, false, 224.66f, 128f)
                close()
                moveTo(128f, 56f)
                arcToRelative(72f, 72f, 0f, true, true, -72f, 72f)
                arcTo(72.08f, 72.08f, 0f, false, true, 128f, 56f)
                close()
                moveToRelative(-8f, 72f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, 8f)
                horizontalLineToRelative(48f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                horizontalLineTo(136f)
                verticalLineTo(80f)
                arcToRelative(8f, 8f, 0f, false, false, -16f, 0f)
                close()
                moveToRelative(40f, -80f)
                arcToRelative(12f, 12f, 0f, true, false, -12f, -12f)
                arcTo(12f, 12f, 0f, false, false, 160f, 48f)
                close()
            }
        }.build()
        return _ClockCountdown!!
    }

@Suppress("ObjectPropertyName")
private var _ClockCountdown: ImageVector? = null
