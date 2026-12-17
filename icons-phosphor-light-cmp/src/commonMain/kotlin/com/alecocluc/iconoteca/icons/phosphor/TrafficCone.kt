package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.TrafficCone: ImageVector
    get() {
        if (_TrafficCone != null) {
            return _TrafficCone!!
        }
        _TrafficCone = ImageVector.Builder(
            name = "TrafficCone",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(232f, 210f)
                horizontalLineTo(212.27f)
                lineTo(151.54f, 35.4f)
                arcTo(14f, 14f, 0f, false, false, 138.31f, 26f)
                horizontalLineTo(117.69f)
                arcToRelative(14f, 14f, 0f, false, false, -13.23f, 9.4f)
                lineTo(43.73f, 210f)
                horizontalLineTo(24f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineTo(232f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                close()
                moveTo(94f, 102f)
                horizontalLineToRelative(68f)
                lineToRelative(18.08f, 52f)
                horizontalLineTo(75.92f)
                close()
                moveToRelative(21.8f, -62.66f)
                arcTo(2f, 2f, 0f, false, true, 117.69f, 38f)
                horizontalLineToRelative(20.62f)
                arcToRelative(2f, 2f, 0f, false, true, 1.89f, 1.34f)
                lineTo(157.82f, 90f)
                horizontalLineTo(98.18f)
                close()
                moveTo(71.74f, 166f)
                horizontalLineTo(184.26f)
                lineToRelative(15.3f, 44f)
                horizontalLineTo(56.44f)
                close()
            }
        }.build()
        return _TrafficCone!!
    }

@Suppress("ObjectPropertyName")
private var _TrafficCone: ImageVector? = null
