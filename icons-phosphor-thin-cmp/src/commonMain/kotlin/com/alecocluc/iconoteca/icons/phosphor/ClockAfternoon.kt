package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.ClockAfternoon: ImageVector
    get() {
        if (_ClockAfternoon != null) {
            return _ClockAfternoon!!
        }
        _ClockAfternoon = ImageVector.Builder(
            name = "ClockAfternoon",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 28f)
                arcTo(100f, 100f, 0f, true, false, 228f, 128f)
                arcTo(100.11f, 100.11f, 0f, false, false, 128f, 28f)
                close()
                moveToRelative(0f, 192f)
                arcToRelative(92f, 92f, 0f, true, true, 92f, -92f)
                arcTo(92.1f, 92.1f, 0f, false, true, 128f, 220f)
                close()
                moveToRelative(60f, -92f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(137.66f)
                lineToRelative(33.17f, 33.17f)
                arcToRelative(4f, 4f, 0f, false, true, -5.66f, 5.66f)
                lineToRelative(-40f, -40f)
                arcTo(4f, 4f, 0f, false, true, 128f, 124f)
                horizontalLineToRelative(56f)
                arcTo(4f, 4f, 0f, false, true, 188f, 128f)
                close()
            }
        }.build()
        return _ClockAfternoon!!
    }

@Suppress("ObjectPropertyName")
private var _ClockAfternoon: ImageVector? = null
