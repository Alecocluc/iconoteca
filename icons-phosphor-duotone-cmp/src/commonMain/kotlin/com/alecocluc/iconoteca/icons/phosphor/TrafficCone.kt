package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.TrafficCone: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(188.52f, 160f)
                horizontalLineToRelative(-121f)
                lineTo(89.74f, 96f)
                horizontalLineToRelative(76.52f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(232f, 208f)
                horizontalLineTo(213.69f)
                lineTo(153.42f, 34.75f)
                arcTo(16f, 16f, 0f, false, false, 138.31f, 24f)
                horizontalLineTo(117.69f)
                arcToRelative(16f, 16f, 0f, false, false, -15.11f, 10.74f)
                lineTo(42.31f, 208f)
                horizontalLineTo(24f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineTo(232f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                close()
                moveTo(117.69f, 40f)
                horizontalLineToRelative(20.62f)
                lineTo(155f, 88f)
                horizontalLineTo(101f)
                close()
                moveTo(95.43f, 104f)
                horizontalLineToRelative(65.14f)
                lineToRelative(16.7f, 48f)
                horizontalLineTo(78.73f)
                close()
                moveTo(59.25f, 208f)
                lineToRelative(13.92f, -40f)
                horizontalLineTo(182.83f)
                lineToRelative(13.92f, 40f)
                close()
            }
        }.build()
        return _TrafficCone!!
    }

@Suppress("ObjectPropertyName")
private var _TrafficCone: ImageVector? = null
