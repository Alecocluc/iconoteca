package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.YinYang: ImageVector
    get() {
        if (_YinYang != null) {
            return _YinYang!!
        }
        _YinYang = ImageVector.Builder(
            name = "YinYang",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 26f)
                arcTo(102f, 102f, 0f, true, false, 230f, 128f)
                arcTo(102.12f, 102.12f, 0f, false, false, 128f, 26f)
                close()
                moveTo(38f, 128f)
                arcToRelative(90.1f, 90.1f, 0f, false, true, 90f, -90f)
                arcToRelative(42f, 42f, 0f, false, true, 0f, 84f)
                arcToRelative(54f, 54f, 0f, false, false, -44.88f, 84f)
                arcTo(90.06f, 90.06f, 0f, false, true, 38f, 128f)
                close()
                moveToRelative(90f, 90f)
                arcToRelative(42f, 42f, 0f, false, true, 0f, -84f)
                arcToRelative(54f, 54f, 0f, false, false, 44.88f, -84f)
                arcTo(90f, 90f, 0f, false, true, 128f, 218f)
                close()
                moveToRelative(12f, -42f)
                arcToRelative(12f, 12f, 0f, true, true, -12f, -12f)
                arcTo(12f, 12f, 0f, false, true, 140f, 176f)
                close()
                moveTo(118f, 80f)
                arcToRelative(10f, 10f, 0f, true, true, 10f, 10f)
                arcTo(10f, 10f, 0f, false, true, 118f, 80f)
                close()
            }
        }.build()
        return _YinYang!!
    }

@Suppress("ObjectPropertyName")
private var _YinYang: ImageVector? = null
