package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.ArrowFatRight: ImageVector
    get() {
        if (_ArrowFatRight != null) {
            return _ArrowFatRight!!
        }
        _ArrowFatRight = ImageVector.Builder(
            name = "ArrowFatRight",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(236.24f, 123.76f)
                lineToRelative(-96f, -96f)
                arcTo(6f, 6f, 0f, false, false, 130f, 32f)
                verticalLineTo(74f)
                horizontalLineTo(48f)
                arcTo(14f, 14f, 0f, false, false, 34f, 88f)
                verticalLineToRelative(80f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, 14f)
                horizontalLineToRelative(82f)
                verticalLineToRelative(42f)
                arcToRelative(6f, 6f, 0f, false, false, 10.24f, 4.24f)
                lineToRelative(96f, -96f)
                arcTo(6f, 6f, 0f, false, false, 236.24f, 123.76f)
                close()
                moveTo(142f, 209.51f)
                verticalLineTo(176f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, -6f)
                horizontalLineTo(48f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(88f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineToRelative(88f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, -6f)
                verticalLineTo(46.49f)
                lineTo(223.51f, 128f)
                close()
            }
        }.build()
        return _ArrowFatRight!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowFatRight: ImageVector? = null
