package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.PlayCircle: ImageVector
    get() {
        if (_PlayCircle != null) {
            return _PlayCircle!!
        }
        _PlayCircle = ImageVector.Builder(
            name = "PlayCircle",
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
                moveToRelative(34.22f, -95.33f)
                lineToRelative(-48f, -32f)
                arcTo(4f, 4f, 0f, false, false, 108f, 96f)
                verticalLineToRelative(64f)
                arcToRelative(4f, 4f, 0f, false, false, 2.11f, 3.53f)
                arcToRelative(4f, 4f, 0f, false, false, 4.11f, -0.2f)
                lineToRelative(48f, -32f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -6.66f)
                close()
                moveTo(116f, 152.53f)
                verticalLineTo(103.47f)
                lineTo(152.79f, 128f)
                close()
            }
        }.build()
        return _PlayCircle!!
    }

@Suppress("ObjectPropertyName")
private var _PlayCircle: ImageVector? = null
