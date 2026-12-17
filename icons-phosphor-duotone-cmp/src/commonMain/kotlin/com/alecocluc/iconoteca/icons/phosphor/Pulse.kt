package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Pulse: ImageVector
    get() {
        if (_Pulse != null) {
            return _Pulse!!
        }
        _Pulse = ImageVector.Builder(
            name = "Pulse",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(96f, 40f)
                lineToRelative(33.52f, 88f)
                horizontalLineTo(56f)
                close()
                moveToRelative(104f, 88f)
                horizontalLineTo(129.52f)
                lineTo(160f, 208f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(240f, 128f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(204.94f)
                lineToRelative(-37.78f, 75.58f)
                arcTo(8f, 8f, 0f, false, true, 160f, 216f)
                horizontalLineToRelative(-0.4f)
                arcToRelative(8f, 8f, 0f, false, true, -7.08f, -5.14f)
                lineTo(95.35f, 60.76f)
                lineTo(63.28f, 131.31f)
                arcTo(8f, 8f, 0f, false, true, 56f, 136f)
                horizontalLineTo(24f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineTo(50.85f)
                lineTo(88.72f, 36.69f)
                arcToRelative(8f, 8f, 0f, false, true, 14.76f, 0.46f)
                lineToRelative(57.51f, 151f)
                lineToRelative(31.85f, -63.71f)
                arcTo(8f, 8f, 0f, false, true, 200f, 120f)
                horizontalLineToRelative(32f)
                arcTo(8f, 8f, 0f, false, true, 240f, 128f)
                close()
            }
        }.build()
        return _Pulse!!
    }

@Suppress("ObjectPropertyName")
private var _Pulse: ImageVector? = null
