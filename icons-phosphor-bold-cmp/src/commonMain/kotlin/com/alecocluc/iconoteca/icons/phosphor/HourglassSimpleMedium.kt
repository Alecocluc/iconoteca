package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.HourglassSimpleMedium: ImageVector
    get() {
        if (_HourglassSimpleMedium != null) {
            return _HourglassSimpleMedium!!
        }
        _HourglassSimpleMedium = ImageVector.Builder(
            name = "HourglassSimpleMedium",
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
                moveTo(107.75f, 92f)
                horizontalLineToRelative(40.5f)
                lineTo(128f, 111.39f)
                close()
                moveTo(190f, 52f)
                lineTo(173.31f, 68f)
                horizontalLineTo(82.69f)
                lineTo(66f, 52f)
                close()
                moveTo(66f, 204f)
                lineToRelative(50f, -47.9f)
                verticalLineTo(168f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineTo(156.1f)
                lineTo(190f, 204f)
                close()
            }
        }.build()
        return _HourglassSimpleMedium!!
    }

@Suppress("ObjectPropertyName")
private var _HourglassSimpleMedium: ImageVector? = null
