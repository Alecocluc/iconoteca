package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Infinity: ImageVector
    get() {
        if (_Infinity != null) {
            return _Infinity!!
        }
        _Infinity = ImageVector.Builder(
            name = "Infinity",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(246f, 128f)
                arcToRelative(54f, 54f, 0f, false, true, -92.18f, 38.18f)
                arcToRelative(3.07f, 3.07f, 0f, false, true, -0.25f, -0.26f)
                lineToRelative(-60f, -67.74f)
                arcToRelative(42f, 42f, 0f, true, false, 0f, 59.64f)
                lineToRelative(8.57f, -9.67f)
                arcToRelative(6f, 6f, 0f, true, true, 9f, 8f)
                lineToRelative(-8.69f, 9.81f)
                arcToRelative(3.07f, 3.07f, 0f, false, true, -0.25f, 0.26f)
                arcToRelative(54f, 54f, 0f, true, true, 0f, -76.36f)
                arcToRelative(3.07f, 3.07f, 0f, false, true, 0.25f, 0.26f)
                lineToRelative(60f, 67.74f)
                arcToRelative(42f, 42f, 0f, true, false, 0f, -59.64f)
                lineToRelative(-8.57f, 9.67f)
                arcToRelative(6f, 6f, 0f, true, true, -9f, -8f)
                lineToRelative(8.69f, -9.81f)
                arcToRelative(3.07f, 3.07f, 0f, false, true, 0.25f, -0.26f)
                arcTo(54f, 54f, 0f, false, true, 246f, 128f)
                close()
            }
        }.build()
        return _Infinity!!
    }

@Suppress("ObjectPropertyName")
private var _Infinity: ImageVector? = null
