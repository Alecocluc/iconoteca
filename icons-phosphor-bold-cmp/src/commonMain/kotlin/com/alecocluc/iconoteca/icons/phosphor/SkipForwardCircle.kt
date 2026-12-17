package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.SkipForwardCircle: ImageVector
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
                moveTo(128f, 20f)
                arcTo(108f, 108f, 0f, true, false, 236f, 128f)
                arcTo(108.12f, 108.12f, 0f, false, false, 128f, 20f)
                close()
                moveToRelative(0f, 192f)
                arcToRelative(84f, 84f, 0f, true, true, 84f, -84f)
                arcTo(84.09f, 84.09f, 0f, false, true, 128f, 212f)
                close()
                moveTo(160f, 76f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, 12f)
                verticalLineToRelative(18.35f)
                lineTo(102.36f, 77.82f)
                arcTo(12f, 12f, 0f, false, false, 84f, 88f)
                verticalLineToRelative(80f)
                arcToRelative(12f, 12f, 0f, false, false, 18.36f, 10.18f)
                lineTo(148f, 149.65f)
                verticalLineTo(168f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineTo(88f)
                arcTo(12f, 12f, 0f, false, false, 160f, 76f)
                close()
                moveToRelative(-52f, 70.35f)
                verticalLineToRelative(-36.7f)
                lineTo(137.36f, 128f)
                close()
            }
        }.build()
        return _SkipForwardCircle!!
    }

@Suppress("ObjectPropertyName")
private var _SkipForwardCircle: ImageVector? = null
