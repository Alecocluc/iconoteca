package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.ChartPie: ImageVector
    get() {
        if (_ChartPie != null) {
            return _ChartPie!!
        }
        _ChartPie = ImageVector.Builder(
            name = "ChartPie",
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
                moveToRelative(12f, 24.87f)
                arcTo(84f, 84f, 0f, false, true, 194f, 76.07f)
                lineTo(140f, 107.22f)
                close()
                moveTo(50f, 159.17f)
                arcToRelative(83.94f, 83.94f, 0f, false, true, 66f, -114.3f)
                verticalLineToRelative(76.2f)
                close()
                moveTo(128f, 212f)
                arcToRelative(83.88f, 83.88f, 0f, false, true, -65.95f, -32.07f)
                lineTo(206f, 96.83f)
                arcTo(84f, 84f, 0f, false, true, 128f, 212f)
                close()
            }
        }.build()
        return _ChartPie!!
    }

@Suppress("ObjectPropertyName")
private var _ChartPie: ImageVector? = null
