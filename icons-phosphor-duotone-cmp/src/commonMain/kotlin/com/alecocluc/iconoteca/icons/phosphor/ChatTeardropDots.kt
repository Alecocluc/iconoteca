package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.ChatTeardropDots: ImageVector
    get() {
        if (_ChatTeardropDots != null) {
            return _ChatTeardropDots!!
        }
        _ChatTeardropDots = ImageVector.Builder(
            name = "ChatTeardropDots",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(224f, 124f)
                horizontalLineToRelative(0f)
                arcToRelative(92f, 92f, 0f, false, true, -92f, 92f)
                horizontalLineTo(47.67f)
                arcTo(7.66f, 7.66f, 0f, false, true, 40f, 208.33f)
                verticalLineTo(124f)
                arcToRelative(92f, 92f, 0f, false, true, 92f, -92f)
                horizontalLineToRelative(0f)
                arcTo(92f, 92f, 0f, false, true, 224f, 124f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(132f, 24f)
                arcTo(100.11f, 100.11f, 0f, false, false, 32f, 124f)
                verticalLineToRelative(84.33f)
                arcTo(15.69f, 15.69f, 0f, false, false, 47.67f, 224f)
                horizontalLineTo(132f)
                arcToRelative(100f, 100f, 0f, false, false, 0f, -200f)
                close()
                moveToRelative(0f, 184f)
                horizontalLineTo(48f)
                verticalLineTo(124f)
                arcToRelative(84f, 84f, 0f, true, true, 84f, 84f)
                close()
                moveToRelative(12f, -80f)
                arcToRelative(12f, 12f, 0f, true, true, -12f, -12f)
                arcTo(12f, 12f, 0f, false, true, 144f, 128f)
                close()
                moveToRelative(-44f, 0f)
                arcToRelative(12f, 12f, 0f, true, true, -12f, -12f)
                arcTo(12f, 12f, 0f, false, true, 100f, 128f)
                close()
                moveToRelative(88f, 0f)
                arcToRelative(12f, 12f, 0f, true, true, -12f, -12f)
                arcTo(12f, 12f, 0f, false, true, 188f, 128f)
                close()
            }
        }.build()
        return _ChatTeardropDots!!
    }

@Suppress("ObjectPropertyName")
private var _ChatTeardropDots: ImageVector? = null
