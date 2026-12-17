package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Prohibit: ImageVector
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
                moveTo(128f, 28f)
                arcTo(100f, 100f, 0f, true, false, 228f, 128f)
                arcTo(100.11f, 100.11f, 0f, false, false, 128f, 28f)
                close()
                moveToRelative(92f, 100f)
                arcToRelative(91.67f, 91.67f, 0f, false, true, -24.21f, 62.13f)
                lineTo(65.87f, 60.21f)
                arcTo(92f, 92f, 0f, false, true, 220f, 128f)
                close()
                moveTo(36f, 128f)
                arcTo(91.67f, 91.67f, 0f, false, true, 60.21f, 65.87f)
                lineTo(190.13f, 195.79f)
                arcTo(92f, 92f, 0f, false, true, 36f, 128f)
                close()
            }
        }.build()
        return _Prohibit!!
    }

@Suppress("ObjectPropertyName")
private var _Prohibit: ImageVector? = null
