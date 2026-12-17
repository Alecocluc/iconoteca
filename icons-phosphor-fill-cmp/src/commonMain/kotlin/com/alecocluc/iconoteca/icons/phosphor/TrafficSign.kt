package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.TrafficSign: ImageVector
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
                moveTo(243.15f, 116.29f)
                lineTo(139.71f, 12.85f)
                arcToRelative(16.56f, 16.56f, 0f, false, false, -23.42f, 0f)
                lineTo(12.85f, 116.29f)
                arcToRelative(16.56f, 16.56f, 0f, false, false, 0f, 23.42f)
                lineTo(116.29f, 243.15f)
                horizontalLineToRelative(0f)
                arcToRelative(16.56f, 16.56f, 0f, false, false, 23.42f, 0f)
                lineTo(243.15f, 139.71f)
                arcToRelative(16.56f, 16.56f, 0f, false, false, 0f, -23.42f)
                close()
                moveToRelative(-69.49f, 9.37f)
                lineToRelative(-24f, 24f)
                arcToRelative(8f, 8f, 0f, false, true, -11.32f, -11.32f)
                lineTo(148.69f, 128f)
                horizontalLineTo(112f)
                arcToRelative(16f, 16f, 0f, false, false, -16f, 16f)
                verticalLineToRelative(8f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineToRelative(-8f)
                arcToRelative(32f, 32f, 0f, false, true, 32f, -32f)
                horizontalLineToRelative(36.69f)
                lineToRelative(-10.35f, -10.34f)
                arcToRelative(8f, 8f, 0f, false, true, 11.32f, -11.32f)
                lineToRelative(24f, 24f)
                arcTo(8f, 8f, 0f, false, true, 173.66f, 125.66f)
                close()
            }
        }.build()
        return _TrafficSign!!
    }

@Suppress("ObjectPropertyName")
private var _TrafficSign: ImageVector? = null
