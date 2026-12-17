package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.ClockAfternoon: ImageVector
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
                moveTo(128f, 26f)
                arcTo(102f, 102f, 0f, true, false, 230f, 128f)
                arcTo(102.12f, 102.12f, 0f, false, false, 128f, 26f)
                close()
                moveToRelative(0f, 192f)
                arcToRelative(90f, 90f, 0f, true, true, 90f, -90f)
                arcTo(90.1f, 90.1f, 0f, false, true, 128f, 218f)
                close()
                moveToRelative(62f, -90f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, 6f)
                horizontalLineTo(142.49f)
                lineToRelative(29.75f, 29.76f)
                arcToRelative(6f, 6f, 0f, true, true, -8.48f, 8.48f)
                lineToRelative(-40f, -40f)
                arcTo(6f, 6f, 0f, false, true, 128f, 122f)
                horizontalLineToRelative(56f)
                arcTo(6f, 6f, 0f, false, true, 190f, 128f)
                close()
            }
        }.build()
        return _ClockAfternoon!!
    }

@Suppress("ObjectPropertyName")
private var _ClockAfternoon: ImageVector? = null
