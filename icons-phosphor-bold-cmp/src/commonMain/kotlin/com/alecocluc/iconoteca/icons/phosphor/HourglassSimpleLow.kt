package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.HourglassSimpleLow: ImageVector
    get() {
        if (_HourglassSimpleLow != null) {
            return _HourglassSimpleLow!!
        }
        _HourglassSimpleLow = ImageVector.Builder(
            name = "HourglassSimpleLow",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(214f, 193.68f)
                lineTo(145.35f, 128f)
                lineTo(214f, 62.32f)
                lineToRelative(0.18f, -0.18f)
                arcTo(20f, 20f, 0f, false, false, 200f, 28f)
                horizontalLineTo(56f)
                arcTo(20f, 20f, 0f, false, false, 41.87f, 62.14f)
                lineToRelative(0.18f, 0.18f)
                lineTo(110.65f, 128f)
                lineToRelative(-68.6f, 65.68f)
                lineToRelative(-0.18f, 0.18f)
                arcTo(20f, 20f, 0f, false, false, 56f, 228f)
                horizontalLineTo(200f)
                arcToRelative(20f, 20f, 0f, false, false, 14.14f, -34.14f)
                close()
                moveTo(148.25f, 164f)
                horizontalLineToRelative(-40.5f)
                lineTo(128f, 144.61f)
                close()
                moveTo(190f, 52f)
                lineToRelative(-62f, 59.39f)
                lineTo(66f, 52f)
                close()
                moveTo(66f, 204f)
                lineToRelative(16.71f, -16f)
                horizontalLineToRelative(90.62f)
                lineTo(190f, 204f)
                close()
            }
        }.build()
        return _HourglassSimpleLow!!
    }

@Suppress("ObjectPropertyName")
private var _HourglassSimpleLow: ImageVector? = null
