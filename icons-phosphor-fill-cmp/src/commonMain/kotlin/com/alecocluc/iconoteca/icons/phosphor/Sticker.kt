package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.Sticker: ImageVector
    get() {
        if (_Sticker != null) {
            return _Sticker!!
        }
        _Sticker = ImageVector.Builder(
            name = "Sticker",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(168f, 32f)
                horizontalLineTo(88f)
                arcTo(56.06f, 56.06f, 0f, false, false, 32f, 88f)
                verticalLineToRelative(80f)
                arcToRelative(56.06f, 56.06f, 0f, false, false, 56f, 56f)
                horizontalLineToRelative(48f)
                arcToRelative(8.07f, 8.07f, 0f, false, false, 2.53f, -0.41f)
                curveToRelative(26.23f, -8.75f, 76.31f, -58.83f, 85.06f, -85.06f)
                arcTo(8.07f, 8.07f, 0f, false, false, 224f, 136f)
                verticalLineTo(88f)
                arcTo(56.06f, 56.06f, 0f, false, false, 168f, 32f)
                close()
                moveTo(136f, 207.42f)
                verticalLineTo(176f)
                arcToRelative(40f, 40f, 0f, false, true, 40f, -40f)
                horizontalLineToRelative(31.42f)
                curveTo(198.16f, 157.55f, 157.55f, 198.16f, 136f, 207.42f)
                close()
            }
        }.build()
        return _Sticker!!
    }

@Suppress("ObjectPropertyName")
private var _Sticker: ImageVector? = null
