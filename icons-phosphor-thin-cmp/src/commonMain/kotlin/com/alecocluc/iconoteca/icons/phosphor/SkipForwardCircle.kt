package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.SkipForwardCircle: ImageVector
    get() {
        if (_SkipForwardCircle != null) {
            return _SkipForwardCircle!!
        }
        _SkipForwardCircle = ImageVector.Builder(
            name = "SkipForwardCircle",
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
                moveTo(160f, 84f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineToRelative(32.78f)
                lineTo(98.12f, 84.61f)
                arcTo(4f, 4f, 0f, false, false, 92f, 88f)
                verticalLineToRelative(80f)
                arcToRelative(4f, 4f, 0f, false, false, 2.06f, 3.5f)
                arcTo(4.06f, 4.06f, 0f, false, false, 96f, 172f)
                arcToRelative(4f, 4f, 0f, false, false, 2.12f, -0.61f)
                lineTo(156f, 135.22f)
                verticalLineTo(168f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(88f)
                arcTo(4f, 4f, 0f, false, false, 160f, 84f)
                close()
                moveToRelative(-60f, 76.78f)
                verticalLineTo(95.22f)
                lineTo(152.45f, 128f)
                close()
            }
        }.build()
        return _SkipForwardCircle!!
    }

@Suppress("ObjectPropertyName")
private var _SkipForwardCircle: ImageVector? = null
