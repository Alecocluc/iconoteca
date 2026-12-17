package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Regular.UniteSquare: ImageVector
    get() {
        if (_UniteSquare != null) {
            return _UniteSquare!!
        }
        _UniteSquare = ImageVector.Builder(
            name = "UniteSquare",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(224f, 152f)
                verticalLineTo(96f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, -8f)
                horizontalLineTo(168f)
                verticalLineTo(40f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, -8f)
                horizontalLineTo(40f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineToRelative(64f)
                horizontalLineToRelative(0f)
                verticalLineToRelative(56f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, 8f)
                horizontalLineTo(88f)
                verticalLineToRelative(48f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, 8f)
                horizontalLineTo(216f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                verticalLineTo(152f)
                close()
                moveToRelative(-68.69f, 56f)
                lineTo(48f, 100.69f)
                verticalLineTo(59.31f)
                lineTo(196.69f, 208f)
                close()
                moveToRelative(-96f, -160f)
                horizontalLineToRelative(41.38f)
                lineTo(208f, 155.31f)
                verticalLineToRelative(41.38f)
                close()
                moveTo(208f, 132.69f)
                lineTo(179.31f, 104f)
                horizontalLineTo(208f)
                close()
                moveToRelative(-56f, -56f)
                lineTo(123.31f, 48f)
                horizontalLineTo(152f)
                close()
                moveTo(48f, 123.31f)
                lineTo(76.69f, 152f)
                horizontalLineTo(48f)
                close()
                moveToRelative(56f, 56f)
                lineTo(132.69f, 208f)
                horizontalLineTo(104f)
                close()
            }
        }.build()
        return _UniteSquare!!
    }

@Suppress("ObjectPropertyName")
private var _UniteSquare: ImageVector? = null
