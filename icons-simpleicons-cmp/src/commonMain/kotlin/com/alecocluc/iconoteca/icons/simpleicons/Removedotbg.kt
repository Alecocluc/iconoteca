package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Removedotbg: ImageVector
    get() {
        if (_Removedotbg != null) {
            return _Removedotbg!!
        }
        _Removedotbg = ImageVector.Builder(
            name = "Removedotbg",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(23.729f, 13.55f)
                lineToRelative(-1.903f, -0.995f)
                lineToRelative(-9.134f, 4.776f)
                arcToRelative(1.497f, 1.497f, 0f, false, true, -1.383f, 0.002f)
                lineToRelative(-9.137f, -4.778f)
                lineToRelative(-1.903f, 0.995f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 0.888f)
                lineToRelative(11.499f, 6.011f)
                arcToRelative(0.495f, 0.495f, 0f, false, false, 0.462f, 0f)
                lineToRelative(11.499f, -6.011f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.888f)
                close()
                moveTo(0.269f, 10.447f)
                lineToRelative(11.499f, 6.013f)
                arcToRelative(0.495f, 0.495f, 0f, false, false, 0.462f, 0f)
                lineToRelative(11.499f, -6.013f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.887f)
                lineToRelative(-11.5f, -6.012f)
                arcToRelative(0.505f, 0.505f, 0f, false, false, -0.462f, 0f)
                lineTo(0.268f, 9.559f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.001f, 0.887f)
                close()
            }
        }.build()
        return _Removedotbg!!
    }

@Suppress("ObjectPropertyName")
private var _Removedotbg: ImageVector? = null
