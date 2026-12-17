package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Regular.ExcludeSquare: ImageVector
    get() {
        if (_ExcludeSquare != null) {
            return _ExcludeSquare!!
        }
        _ExcludeSquare = ImageVector.Builder(
            name = "ExcludeSquare",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(224f, 160f)
                verticalLineTo(96f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, -8f)
                horizontalLineTo(168f)
                verticalLineTo(40f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, -8f)
                horizontalLineTo(40f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineTo(96f)
                horizontalLineToRelative(0f)
                verticalLineToRelative(64f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, 8f)
                horizontalLineTo(88f)
                verticalLineToRelative(48f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, 8f)
                horizontalLineTo(216f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                verticalLineTo(160f)
                close()
                moveToRelative(-60.69f, 48f)
                lineToRelative(-40f, -40f)
                horizontalLineToRelative(33.38f)
                lineToRelative(40f, 40f)
                close()
                moveTo(48f, 59.31f)
                lineToRelative(40f, 40f)
                verticalLineToRelative(33.38f)
                lineToRelative(-40f, -40f)
                close()
                moveTo(92.69f, 48f)
                lineToRelative(40f, 40f)
                horizontalLineTo(99.31f)
                lineToRelative(-40f, -40f)
                close()
                moveTo(104f, 152f)
                horizontalLineToRelative(0f)
                verticalLineTo(104f)
                horizontalLineToRelative(48f)
                verticalLineToRelative(48f)
                close()
                moveToRelative(64f, 4.69f)
                verticalLineTo(123.31f)
                lineToRelative(40f, 40f)
                verticalLineToRelative(33.38f)
                close()
                moveToRelative(40f, -16f)
                lineTo(171.31f, 104f)
                horizontalLineTo(208f)
                close()
                moveToRelative(-56f, -56f)
                lineTo(115.31f, 48f)
                horizontalLineTo(152f)
                close()
                moveTo(48f, 115.31f)
                lineTo(84.69f, 152f)
                horizontalLineTo(48f)
                close()
                moveToRelative(56f, 56f)
                lineTo(140.69f, 208f)
                horizontalLineTo(104f)
                close()
            }
        }.build()
        return _ExcludeSquare!!
    }

@Suppress("ObjectPropertyName")
private var _ExcludeSquare: ImageVector? = null
