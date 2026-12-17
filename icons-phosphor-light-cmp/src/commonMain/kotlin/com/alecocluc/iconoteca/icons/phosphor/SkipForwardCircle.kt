package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.SkipForwardCircle: ImageVector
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
                moveTo(128f, 26f)
                arcTo(102f, 102f, 0f, true, false, 230f, 128f)
                arcTo(102.12f, 102.12f, 0f, false, false, 128f, 26f)
                close()
                moveToRelative(0f, 192f)
                arcToRelative(90f, 90f, 0f, true, true, 90f, -90f)
                arcTo(90.1f, 90.1f, 0f, false, true, 128f, 218f)
                close()
                moveTo(160f, 82f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, 6f)
                verticalLineToRelative(29.17f)
                lineTo(99.18f, 82.91f)
                arcTo(6f, 6f, 0f, false, false, 90f, 88f)
                verticalLineToRelative(80f)
                arcToRelative(6f, 6f, 0f, false, false, 9.18f, 5.09f)
                lineTo(154f, 138.83f)
                verticalLineTo(168f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(88f)
                arcTo(6f, 6f, 0f, false, false, 160f, 82f)
                close()
                moveToRelative(-58f, 75.17f)
                verticalLineTo(98.83f)
                lineTo(148.68f, 128f)
                close()
            }
        }.build()
        return _SkipForwardCircle!!
    }

@Suppress("ObjectPropertyName")
private var _SkipForwardCircle: ImageVector? = null
