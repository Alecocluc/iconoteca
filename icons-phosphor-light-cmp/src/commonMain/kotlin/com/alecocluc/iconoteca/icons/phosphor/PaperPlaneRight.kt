package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.PaperPlaneRight: ImageVector
    get() {
        if (_PaperPlaneRight != null) {
            return _PaperPlaneRight!!
        }
        _PaperPlaneRight = ImageVector.Builder(
            name = "PaperPlaneRight",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(222.88f, 115.69f)
                lineToRelative(-168f, -95.88f)
                arcToRelative(14f, 14f, 0f, false, false, -20f, 16.85f)
                lineToRelative(31f, 90.48f)
                lineToRelative(0f, 0.07f)
                arcToRelative(2.11f, 2.11f, 0f, false, true, 0f, 1.42f)
                lineToRelative(-31f, 90.64f)
                arcTo(14f, 14f, 0f, false, false, 48f, 238f)
                arcToRelative(14.11f, 14.11f, 0f, false, false, 6.92f, -1.83f)
                lineTo(222.84f, 140.1f)
                arcToRelative(14f, 14f, 0f, false, false, 0f, -24.41f)
                close()
                moveToRelative(-5.95f, 14f)
                lineTo(49f, 225.73f)
                arcToRelative(1.87f, 1.87f, 0f, false, true, -2.27f, -0.22f)
                arcToRelative(1.92f, 1.92f, 0f, false, true, -0.56f, -2.28f)
                lineTo(76.7f, 134f)
                horizontalLineTo(136f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                horizontalLineTo(76.78f)
                lineTo(46.14f, 32.7f)
                arcTo(2f, 2f, 0f, false, true, 49f, 30.25f)
                lineToRelative(168f, 95.89f)
                arcToRelative(1.93f, 1.93f, 0f, false, true, 1f, 1.74f)
                arcTo(2f, 2f, 0f, false, true, 216.93f, 129.66f)
                close()
            }
        }.build()
        return _PaperPlaneRight!!
    }

@Suppress("ObjectPropertyName")
private var _PaperPlaneRight: ImageVector? = null
