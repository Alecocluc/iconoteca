package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Sticker: ImageVector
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
                moveTo(168f, 36f)
                horizontalLineTo(88f)
                arcTo(52.06f, 52.06f, 0f, false, false, 36f, 88f)
                verticalLineToRelative(80f)
                arcToRelative(52.06f, 52.06f, 0f, false, false, 52f, 52f)
                horizontalLineToRelative(48f)
                arcToRelative(3.83f, 3.83f, 0f, false, false, 1.26f, -0.21f)
                curveToRelative(25.46f, -8.48f, 74.05f, -57.07f, 82.53f, -82.53f)
                arcTo(3.83f, 3.83f, 0f, false, false, 220f, 136f)
                verticalLineTo(88f)
                arcTo(52.06f, 52.06f, 0f, false, false, 168f, 36f)
                close()
                moveTo(44f, 168f)
                verticalLineTo(88f)
                arcTo(44.05f, 44.05f, 0f, false, true, 88f, 44f)
                horizontalLineToRelative(80f)
                arcToRelative(44.05f, 44.05f, 0f, false, true, 44f, 44f)
                verticalLineToRelative(44f)
                horizontalLineTo(184f)
                arcToRelative(52.06f, 52.06f, 0f, false, false, -52f, 52f)
                verticalLineToRelative(28f)
                horizontalLineTo(88f)
                arcTo(44.05f, 44.05f, 0f, false, true, 44f, 168f)
                close()
                moveToRelative(96f, 42f)
                verticalLineTo(184f)
                arcToRelative(44.05f, 44.05f, 0f, false, true, 44f, -44f)
                horizontalLineToRelative(26f)
                curveTo(198.9f, 162.23f, 162.23f, 198.9f, 140f, 210f)
                close()
            }
        }.build()
        return _Sticker!!
    }

@Suppress("ObjectPropertyName")
private var _Sticker: ImageVector? = null
