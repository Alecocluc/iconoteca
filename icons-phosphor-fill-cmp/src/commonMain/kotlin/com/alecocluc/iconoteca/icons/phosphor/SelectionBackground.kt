package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.SelectionBackground: ImageVector
    get() {
        if (_SelectionBackground != null) {
            return _SelectionBackground!!
        }
        _SelectionBackground = ImageVector.Builder(
            name = "SelectionBackground",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(72f, 112f)
                horizontalLineToRelative(72f)
                verticalLineToRelative(72f)
                horizontalLineTo(72f)
                close()
                moveTo(224f, 48f)
                verticalLineTo(208f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, 16f)
                horizontalLineTo(48f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, -16f)
                verticalLineTo(48f)
                arcTo(16f, 16f, 0f, false, true, 48f, 32f)
                horizontalLineTo(208f)
                arcTo(16f, 16f, 0f, false, true, 224f, 48f)
                close()
                moveTo(96f, 72f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                horizontalLineToRelative(16f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                horizontalLineTo(112f)
                arcTo(16f, 16f, 0f, false, false, 96f, 72f)
                close()
                moveToRelative(64f, 40f)
                arcToRelative(16f, 16f, 0f, false, false, -16f, -16f)
                horizontalLineTo(72f)
                arcToRelative(16f, 16f, 0f, false, false, -16f, 16f)
                verticalLineToRelative(72f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineToRelative(72f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                close()
                moveToRelative(40f, 16f)
                arcToRelative(8f, 8f, 0f, false, false, -16f, 0f)
                verticalLineToRelative(16f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                close()
                moveToRelative(0f, -56f)
                arcToRelative(16f, 16f, 0f, false, false, -16f, -16f)
                horizontalLineTo(168f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineToRelative(16f)
                verticalLineTo(88f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                close()
            }
        }.build()
        return _SelectionBackground!!
    }

@Suppress("ObjectPropertyName")
private var _SelectionBackground: ImageVector? = null
