package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.Copyleft: ImageVector
    get() {
        if (_Copyleft != null) {
            return _Copyleft!!
        }
        _Copyleft = ImageVector.Builder(
            name = "Copyleft",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 56f)
                arcToRelative(72f, 72f, 0f, true, false, 72f, 72f)
                arcTo(72.08f, 72.08f, 0f, false, false, 128f, 56f)
                close()
                moveToRelative(0f, 120f)
                arcToRelative(47.66f, 47.66f, 0f, false, true, -38.4f, -19.19f)
                arcToRelative(8f, 8f, 0f, false, true, 12.8f, -9.61f)
                arcToRelative(32f, 32f, 0f, true, false, 0f, -38.4f)
                arcToRelative(8f, 8f, 0f, false, true, -12.8f, -9.61f)
                arcTo(48f, 48f, 0f, true, true, 128f, 176f)
                close()
                moveToRelative(0f, -152f)
                arcTo(104f, 104f, 0f, true, false, 232f, 128f)
                arcTo(104f, 104f, 0f, false, false, 128f, 24f)
                close()
                moveToRelative(0f, 192f)
                arcToRelative(88f, 88f, 0f, true, true, 88f, -88f)
                arcTo(88.1f, 88.1f, 0f, false, true, 128f, 216f)
                close()
            }
        }.build()
        return _Copyleft!!
    }

@Suppress("ObjectPropertyName")
private var _Copyleft: ImageVector? = null
