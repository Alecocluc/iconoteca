package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.TrafficCone: ImageVector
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
                moveTo(232f, 204f)
                horizontalLineTo(216.53f)
                lineTo(157.2f, 33.43f)
                arcTo(20f, 20f, 0f, false, false, 138.31f, 20f)
                horizontalLineTo(117.69f)
                arcTo(20f, 20f, 0f, false, false, 98.8f, 33.43f)
                lineTo(39.47f, 204f)
                horizontalLineTo(24f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineTo(232f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                close()
                moveTo(98.27f, 108f)
                horizontalLineToRelative(59.46f)
                lineToRelative(13.91f, 40f)
                horizontalLineTo(84.36f)
                close()
                moveToRelative(22.26f, -64f)
                horizontalLineToRelative(14.94f)
                lineToRelative(13.91f, 40f)
                horizontalLineTo(106.62f)
                close()
                moveTo(76f, 172f)
                horizontalLineTo(180f)
                lineToRelative(11.13f, 32f)
                horizontalLineTo(64.88f)
                close()
            }
        }.build()
        return _TrafficCone!!
    }

@Suppress("ObjectPropertyName")
private var _TrafficCone: ImageVector? = null
