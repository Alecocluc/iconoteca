package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.ArrowFatLeft: ImageVector
    get() {
        if (_ArrowFatLeft != null) {
            return _ArrowFatLeft!!
        }
        _ArrowFatLeft = ImageVector.Builder(
            name = "ArrowFatLeft",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(208f, 74f)
                horizontalLineTo(126f)
                verticalLineTo(32f)
                arcToRelative(6f, 6f, 0f, false, false, -10.24f, -4.24f)
                lineToRelative(-96f, 96f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 8.48f)
                lineToRelative(96f, 96f)
                arcTo(6f, 6f, 0f, false, false, 126f, 224f)
                verticalLineTo(182f)
                horizontalLineToRelative(82f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, -14f)
                verticalLineTo(88f)
                arcTo(14f, 14f, 0f, false, false, 208f, 74f)
                close()
                moveToRelative(2f, 94f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(120f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, 6f)
                verticalLineToRelative(33.51f)
                lineTo(32.49f, 128f)
                lineTo(114f, 46.49f)
                verticalLineTo(80f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, 6f)
                horizontalLineToRelative(88f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                close()
            }
        }.build()
        return _ArrowFatLeft!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowFatLeft: ImageVector? = null
