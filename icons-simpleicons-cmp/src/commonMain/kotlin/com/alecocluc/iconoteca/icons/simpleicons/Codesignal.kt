package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Codesignal: ImageVector
    get() {
        if (_Codesignal != null) {
            return _Codesignal!!
        }
        _Codesignal = ImageVector.Builder(
            name = "Codesignal",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(24f, 1.212f)
                lineTo(13.012f, 2.787f)
                lineTo(12f, 5.62f)
                lineToRelative(-1.01f, -2.833f)
                lineTo(0f, 1.212f)
                lineTo(3.672f, 11.45f)
                lineToRelative(4.512f, 0.646f)
                lineToRelative(3.815f, 10.691f)
                lineToRelative(3.816f, -10.691f)
                lineToRelative(4.512f, -0.646f)
                close()
                moveToRelative(-3.625f, 4.406f)
                lineToRelative(-4.52f, 0.648f)
                lineToRelative(-0.73f, 2.044f)
                lineToRelative(4.517f, -0.647f)
                lineToRelative(-0.734f, 2.047f)
                lineToRelative(-4.514f, 0.647f)
                lineTo(12f, 17.064f)
                lineToRelative(-2.393f, -6.707f)
                lineToRelative(-4.514f, -0.647f)
                lineToRelative(-0.735f, -2.047f)
                lineToRelative(4.518f, 0.647f)
                lineToRelative(-0.73f, -2.044f)
                lineToRelative(-4.52f, -0.648f)
                lineToRelative(-0.735f, -2.047f)
                lineToRelative(6.676f, 0.956f)
                lineTo(12f, 11.345f)
                lineToRelative(2.434f, -6.818f)
                lineToRelative(6.676f, -0.956f)
                close()
            }
        }.build()
        return _Codesignal!!
    }

@Suppress("ObjectPropertyName")
private var _Codesignal: ImageVector? = null
