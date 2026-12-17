package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Prohibit: ImageVector
    get() {
        if (_Prohibit != null) {
            return _Prohibit!!
        }
        _Prohibit = ImageVector.Builder(
            name = "Prohibit",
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
                moveToRelative(90f, 102f)
                arcToRelative(89.6f, 89.6f, 0f, false, true, -22.29f, 59.22f)
                lineTo(68.78f, 60.29f)
                arcTo(89.95f, 89.95f, 0f, false, true, 218f, 128f)
                close()
                moveTo(38f, 128f)
                arcTo(89.6f, 89.6f, 0f, false, true, 60.29f, 68.78f)
                lineTo(187.22f, 195.71f)
                arcTo(89.95f, 89.95f, 0f, false, true, 38f, 128f)
                close()
            }
        }.build()
        return _Prohibit!!
    }

@Suppress("ObjectPropertyName")
private var _Prohibit: ImageVector? = null
