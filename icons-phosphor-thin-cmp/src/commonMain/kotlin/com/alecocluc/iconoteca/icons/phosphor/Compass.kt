package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Compass: ImageVector
    get() {
        if (_Compass != null) {
            return _Compass!!
        }
        _Compass = ImageVector.Builder(
            name = "Compass",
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
                moveToRelative(0f, 192f)
                arcToRelative(92f, 92f, 0f, true, true, 92f, -92f)
                arcTo(92.1f, 92.1f, 0f, false, true, 128f, 220f)
                close()
                moveTo(174.21f, 76.42f)
                lineToRelative(-64f, 32f)
                arcToRelative(4.08f, 4.08f, 0f, false, false, -1.79f, 1.79f)
                lineToRelative(-32f, 64f)
                arcTo(4f, 4f, 0f, false, false, 80f, 180f)
                arcToRelative(4.05f, 4.05f, 0f, false, false, 1.79f, -0.42f)
                lineToRelative(64f, -32f)
                arcToRelative(4.08f, 4.08f, 0f, false, false, 1.79f, -1.79f)
                lineToRelative(32f, -64f)
                arcToRelative(4f, 4f, 0f, false, false, -5.37f, -5.37f)
                close()
                moveTo(141f, 141f)
                lineToRelative(-52.08f, 26f)
                lineTo(115f, 115f)
                lineToRelative(52.08f, -26f)
                close()
            }
        }.build()
        return _Compass!!
    }

@Suppress("ObjectPropertyName")
private var _Compass: ImageVector? = null
