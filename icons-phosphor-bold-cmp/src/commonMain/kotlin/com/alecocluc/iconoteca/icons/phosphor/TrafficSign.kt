package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.TrafficSign: ImageVector
    get() {
        if (_TrafficSign != null) {
            return _TrafficSign!!
        }
        _TrafficSign = ImageVector.Builder(
            name = "TrafficSign",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(246f, 113.46f)
                lineTo(142.54f, 10f)
                arcToRelative(20.57f, 20.57f, 0f, false, false, -29.08f, 0f)
                lineTo(10f, 113.46f)
                arcToRelative(20.57f, 20.57f, 0f, false, false, 0f, 29.08f)
                lineTo(113.46f, 246f)
                horizontalLineToRelative(0f)
                arcToRelative(20.57f, 20.57f, 0f, false, false, 29.08f, 0f)
                lineTo(246f, 142.54f)
                arcToRelative(20.57f, 20.57f, 0f, false, false, 0f, -29.08f)
                close()
                moveTo(128f, 226.57f)
                lineTo(29.43f, 128f)
                lineTo(128f, 29.43f)
                lineTo(226.57f, 128f)
                close()
                moveToRelative(7.51f, -122.08f)
                arcToRelative(12f, 12f, 0f, false, true, 17f, -17f)
                lineToRelative(24f, 24f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, 17f)
                lineToRelative(-24f, 24f)
                arcToRelative(12f, 12f, 0f, false, true, -17f, -17f)
                lineTo(139f, 132f)
                horizontalLineTo(112f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, 12f)
                verticalLineToRelative(4f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                verticalLineToRelative(-4f)
                arcToRelative(36f, 36f, 0f, false, true, 36f, -36f)
                horizontalLineToRelative(27f)
                close()
            }
        }.build()
        return _TrafficSign!!
    }

@Suppress("ObjectPropertyName")
private var _TrafficSign: ImageVector? = null
