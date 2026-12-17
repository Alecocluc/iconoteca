package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.SelectionSlash: ImageVector
    get() {
        if (_SelectionSlash != null) {
            return _SelectionSlash!!
        }
        _SelectionSlash = ImageVector.Builder(
            name = "SelectionSlash",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(208f, 32f)
                horizontalLineTo(48f)
                arcTo(16f, 16f, 0f, false, false, 32f, 48f)
                verticalLineTo(208f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineTo(208f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(48f)
                arcTo(16f, 16f, 0f, false, false, 208f, 32f)
                close()
                moveTo(152f, 56f)
                horizontalLineToRelative(32f)
                arcToRelative(16f, 16f, 0f, false, true, 16f, 16f)
                verticalLineToRelative(32f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(72f)
                horizontalLineTo(152f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                close()
                moveTo(104f, 200f)
                horizontalLineTo(72f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, -16f)
                verticalLineTo(152f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                verticalLineToRelative(32f)
                horizontalLineToRelative(32f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                close()
                moveToRelative(101.66f, 5.66f)
                arcToRelative(8f, 8f, 0f, false, true, -11.32f, 0f)
                lineTo(188.69f, 200f)
                horizontalLineTo(152f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineToRelative(20.69f)
                lineTo(72f, 83.31f)
                verticalLineTo(104f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(67.31f)
                lineToRelative(-5.66f, -5.65f)
                arcTo(8f, 8f, 0f, false, true, 61.66f, 50.34f)
                lineToRelative(8f, 8f)
                horizontalLineToRelative(0f)
                lineToRelative(136f, 136f)
                arcTo(8f, 8f, 0f, false, true, 205.66f, 205.66f)
                close()
            }
        }.build()
        return _SelectionSlash!!
    }

@Suppress("ObjectPropertyName")
private var _SelectionSlash: ImageVector? = null
