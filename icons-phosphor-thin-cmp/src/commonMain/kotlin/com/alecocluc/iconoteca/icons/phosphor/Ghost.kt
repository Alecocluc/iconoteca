package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Ghost: ImageVector
    get() {
        if (_Ghost != null) {
            return _Ghost!!
        }
        _Ghost = ImageVector.Builder(
            name = "Ghost",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(108f, 116f)
                arcToRelative(8f, 8f, 0f, true, true, -8f, -8f)
                arcTo(8f, 8f, 0f, false, true, 108f, 116f)
                close()
                moveToRelative(48f, -8f)
                arcToRelative(8f, 8f, 0f, true, false, 8f, 8f)
                arcTo(8f, 8f, 0f, false, false, 156f, 108f)
                close()
                moveToRelative(64f, 12f)
                verticalLineToRelative(96f)
                arcToRelative(4f, 4f, 0f, false, true, -6.53f, 3.1f)
                lineToRelative(-26.8f, -21.93f)
                lineToRelative(-26.8f, 21.93f)
                arcToRelative(4f, 4f, 0f, false, true, -5.07f, 0f)
                lineTo(128f, 197.17f)
                lineTo(101.2f, 219.1f)
                arcToRelative(4f, 4f, 0f, false, true, -5.07f, 0f)
                lineToRelative(-26.8f, -21.93f)
                lineTo(42.53f, 219.1f)
                arcTo(4f, 4f, 0f, false, true, 36f, 216f)
                verticalLineTo(120f)
                arcToRelative(92f, 92f, 0f, false, true, 184f, 0f)
                close()
                moveToRelative(-8f, 0f)
                arcToRelative(84f, 84f, 0f, false, false, -168f, 0f)
                verticalLineToRelative(87.56f)
                lineTo(66.8f, 188.9f)
                arcToRelative(4f, 4f, 0f, false, true, 5.07f, 0f)
                lineToRelative(26.8f, 21.93f)
                lineToRelative(26.8f, -21.93f)
                arcToRelative(4f, 4f, 0f, false, true, 5.06f, 0f)
                lineToRelative(26.8f, 21.93f)
                lineToRelative(26.8f, -21.93f)
                arcToRelative(4f, 4f, 0f, false, true, 5.07f, 0f)
                lineTo(212f, 207.56f)
                close()
            }
        }.build()
        return _Ghost!!
    }

@Suppress("ObjectPropertyName")
private var _Ghost: ImageVector? = null
