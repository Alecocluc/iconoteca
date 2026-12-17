package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.ChatTeardropText: ImageVector
    get() {
        if (_ChatTeardropText != null) {
            return _ChatTeardropText!!
        }
        _ChatTeardropText = ImageVector.Builder(
            name = "ChatTeardropText",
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
                moveTo(168f, 112f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(96f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineToRelative(64f)
                arcTo(8f, 8f, 0f, false, true, 168f, 112f)
                close()
                moveToRelative(-8f, 24f)
                horizontalLineTo(96f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineToRelative(64f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                close()
                moveToRelative(72f, -12f)
                arcTo(100.11f, 100.11f, 0f, false, true, 132f, 224f)
                horizontalLineTo(47.67f)
                arcTo(15.69f, 15.69f, 0f, false, true, 32f, 208.33f)
                verticalLineTo(124f)
                arcToRelative(100f, 100f, 0f, false, true, 200f, 0f)
                close()
                moveToRelative(-16f, 0f)
                arcToRelative(84f, 84f, 0f, false, false, -168f, 0f)
                verticalLineToRelative(84f)
                horizontalLineToRelative(84f)
                arcTo(84.09f, 84.09f, 0f, false, false, 216f, 124f)
                close()
            }
        }.build()
        return _ChatTeardropText!!
    }

@Suppress("ObjectPropertyName")
private var _ChatTeardropText: ImageVector? = null
