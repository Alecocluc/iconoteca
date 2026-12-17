package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.ArrowFatDown: ImageVector
    get() {
        if (_ArrowFatDown != null) {
            return _ArrowFatDown!!
        }
        _ArrowFatDown = ImageVector.Builder(
            name = "ArrowFatDown",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(229.54f, 133.7f)
                arcTo(6f, 6f, 0f, false, false, 224f, 130f)
                horizontalLineTo(182f)
                verticalLineTo(48f)
                arcToRelative(14f, 14f, 0f, false, false, -14f, -14f)
                horizontalLineTo(88f)
                arcTo(14f, 14f, 0f, false, false, 74f, 48f)
                verticalLineToRelative(82f)
                horizontalLineTo(32f)
                arcToRelative(6f, 6f, 0f, false, false, -4.24f, 10.24f)
                lineToRelative(96f, 96f)
                arcToRelative(6f, 6f, 0f, false, false, 8.48f, 0f)
                lineToRelative(96f, -96f)
                arcTo(6f, 6f, 0f, false, false, 229.54f, 133.7f)
                close()
                moveTo(128f, 223.51f)
                lineTo(46.49f, 142f)
                horizontalLineTo(80f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, -6f)
                verticalLineTo(48f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineToRelative(80f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(88f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, 6f)
                horizontalLineToRelative(33.51f)
                close()
            }
        }.build()
        return _ArrowFatDown!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowFatDown: ImageVector? = null
