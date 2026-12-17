package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.ClockCountdown: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(224f, 128f)
                arcToRelative(96f, 96f, 0f, true, true, -96f, -96f)
                arcTo(96f, 96f, 0f, false, true, 224f, 128f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(232f, 136.66f)
                arcTo(104.12f, 104.12f, 0f, true, true, 119.34f, 24f)
                arcTo(8f, 8f, 0f, false, true, 120.66f, 40f)
                arcTo(88.12f, 88.12f, 0f, true, false, 216f, 135.34f)
                arcTo(8f, 8f, 0f, false, true, 232f, 136.66f)
                close()
                moveTo(120f, 72f)
                verticalLineToRelative(56f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, 8f)
                horizontalLineToRelative(56f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                horizontalLineTo(136f)
                verticalLineTo(72f)
                arcToRelative(8f, 8f, 0f, false, false, -16f, 0f)
                close()
                moveToRelative(40f, -24f)
                arcToRelative(12f, 12f, 0f, true, false, -12f, -12f)
                arcTo(12f, 12f, 0f, false, false, 160f, 48f)
                close()
                moveToRelative(36f, 24f)
                arcToRelative(12f, 12f, 0f, true, false, -12f, -12f)
                arcTo(12f, 12f, 0f, false, false, 196f, 72f)
                close()
                moveToRelative(24f, 36f)
                arcToRelative(12f, 12f, 0f, true, false, -12f, -12f)
                arcTo(12f, 12f, 0f, false, false, 220f, 108f)
                close()
            }
        }.build()
        return _ClockCountdown!!
    }

@Suppress("ObjectPropertyName")
private var _ClockCountdown: ImageVector? = null
