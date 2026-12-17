package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Sticker: ImageVector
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
                moveTo(168f, 34f)
                horizontalLineTo(88f)
                arcTo(54.06f, 54.06f, 0f, false, false, 34f, 88f)
                verticalLineToRelative(80f)
                arcToRelative(54.06f, 54.06f, 0f, false, false, 54f, 54f)
                horizontalLineToRelative(48f)
                arcToRelative(5.86f, 5.86f, 0f, false, false, 1.9f, -0.31f)
                curveToRelative(25.84f, -8.61f, 75.18f, -57.95f, 83.79f, -83.79f)
                arcTo(5.86f, 5.86f, 0f, false, false, 222f, 136f)
                verticalLineTo(88f)
                arcTo(54.06f, 54.06f, 0f, false, false, 168f, 34f)
                close()
                moveTo(46f, 168f)
                verticalLineTo(88f)
                arcTo(42f, 42f, 0f, false, true, 88f, 46f)
                horizontalLineToRelative(80f)
                arcToRelative(42f, 42f, 0f, false, true, 42f, 42f)
                verticalLineToRelative(42f)
                horizontalLineTo(184f)
                arcToRelative(54.06f, 54.06f, 0f, false, false, -54f, 54f)
                verticalLineToRelative(26f)
                horizontalLineTo(88f)
                arcTo(42f, 42f, 0f, false, true, 46f, 168f)
                close()
                moveToRelative(96f, 38.67f)
                verticalLineTo(184f)
                arcToRelative(42f, 42f, 0f, false, true, 42f, -42f)
                horizontalLineToRelative(22.67f)
                curveTo(194.84f, 163.1f, 163.1f, 194.84f, 142f, 206.67f)
                close()
            }
        }.build()
        return _Sticker!!
    }

@Suppress("ObjectPropertyName")
private var _Sticker: ImageVector? = null
