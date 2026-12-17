package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.SkipBackCircle: ImageVector
    get() {
        if (_SkipBackCircle != null) {
            return _SkipBackCircle!!
        }
        _SkipBackCircle = ImageVector.Builder(
            name = "SkipBackCircle",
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
                moveTo(161.94f, 84.5f)
                arcToRelative(4f, 4f, 0f, false, false, -4.06f, 0.11f)
                lineTo(100f, 120.78f)
                verticalLineTo(88f)
                arcToRelative(4f, 4f, 0f, false, false, -8f, 0f)
                verticalLineToRelative(80f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(135.22f)
                lineToRelative(57.88f, 36.17f)
                arcTo(4f, 4f, 0f, false, false, 160f, 172f)
                arcToRelative(4.06f, 4.06f, 0f, false, false, 1.94f, -0.5f)
                arcTo(4f, 4f, 0f, false, false, 164f, 168f)
                verticalLineTo(88f)
                arcTo(4f, 4f, 0f, false, false, 161.94f, 84.5f)
                close()
                moveTo(156f, 160.78f)
                lineTo(103.55f, 128f)
                lineTo(156f, 95.22f)
                close()
            }
        }.build()
        return _SkipBackCircle!!
    }

@Suppress("ObjectPropertyName")
private var _SkipBackCircle: ImageVector? = null
