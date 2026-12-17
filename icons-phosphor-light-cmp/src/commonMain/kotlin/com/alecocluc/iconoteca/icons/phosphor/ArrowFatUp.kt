package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.ArrowFatUp: ImageVector
    get() {
        if (_ArrowFatUp != null) {
            return _ArrowFatUp!!
        }
        _ArrowFatUp = ImageVector.Builder(
            name = "ArrowFatUp",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(228.24f, 115.76f)
                lineToRelative(-96f, -96f)
                arcToRelative(6f, 6f, 0f, false, false, -8.48f, 0f)
                lineToRelative(-96f, 96f)
                arcTo(6f, 6f, 0f, false, false, 32f, 126f)
                horizontalLineTo(74f)
                verticalLineToRelative(82f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, 14f)
                horizontalLineToRelative(80f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, -14f)
                verticalLineTo(126f)
                horizontalLineToRelative(42f)
                arcToRelative(6f, 6f, 0f, false, false, 4.24f, -10.24f)
                close()
                moveTo(176f, 114f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, 6f)
                verticalLineToRelative(88f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(88f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(120f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, -6f)
                horizontalLineTo(46.49f)
                lineTo(128f, 32.49f)
                lineTo(209.51f, 114f)
                close()
            }
        }.build()
        return _ArrowFatUp!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowFatUp: ImageVector? = null
