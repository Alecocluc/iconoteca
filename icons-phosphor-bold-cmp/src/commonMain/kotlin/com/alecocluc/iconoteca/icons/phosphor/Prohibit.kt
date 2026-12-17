package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Prohibit: ImageVector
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
                moveTo(128f, 20f)
                arcTo(108f, 108f, 0f, true, false, 236f, 128f)
                arcTo(108.12f, 108.12f, 0f, false, false, 128f, 20f)
                close()
                moveToRelative(84f, 108f)
                arcToRelative(83.6f, 83.6f, 0f, false, true, -16.75f, 50.28f)
                lineTo(77.72f, 60.75f)
                arcTo(84f, 84f, 0f, false, true, 212f, 128f)
                close()
                moveTo(44f, 128f)
                arcTo(83.6f, 83.6f, 0f, false, true, 60.75f, 77.72f)
                lineTo(178.28f, 195.25f)
                arcTo(84f, 84f, 0f, false, true, 44f, 128f)
                close()
            }
        }.build()
        return _Prohibit!!
    }

@Suppress("ObjectPropertyName")
private var _Prohibit: ImageVector? = null
