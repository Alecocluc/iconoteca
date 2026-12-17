package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.TrafficCone: ImageVector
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
                moveTo(232f, 212f)
                horizontalLineTo(210.84f)
                lineTo(149.65f, 36.06f)
                arcTo(12f, 12f, 0f, false, false, 138.31f, 28f)
                horizontalLineTo(117.69f)
                arcToRelative(12f, 12f, 0f, false, false, -11.34f, 8.06f)
                lineTo(45.16f, 212f)
                horizontalLineTo(24f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineTo(232f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                close()
                moveTo(92.58f, 100f)
                horizontalLineToRelative(70.84f)
                lineToRelative(19.47f, 56f)
                horizontalLineTo(73.11f)
                close()
                moveToRelative(21.33f, -61.31f)
                arcTo(4f, 4f, 0f, false, true, 117.69f, 36f)
                horizontalLineToRelative(20.62f)
                arcToRelative(4f, 4f, 0f, false, true, 3.78f, 2.69f)
                lineTo(160.63f, 92f)
                horizontalLineTo(95.37f)
                close()
                moveTo(70.32f, 164f)
                horizontalLineTo(185.68f)
                lineToRelative(16.69f, 48f)
                horizontalLineTo(53.63f)
                close()
            }
        }.build()
        return _TrafficCone!!
    }

@Suppress("ObjectPropertyName")
private var _TrafficCone: ImageVector? = null
