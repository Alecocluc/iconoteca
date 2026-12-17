package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.ExcludeSquare: ImageVector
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
                moveTo(88f, 88f)
                verticalLineToRelative(80f)
                horizontalLineTo(40f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                verticalLineTo(40f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineTo(160f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, 8f)
                verticalLineTo(88f)
                close()
                moveToRelative(128f, 0f)
                horizontalLineTo(168f)
                verticalLineToRelative(80f)
                horizontalLineTo(88f)
                verticalLineToRelative(48f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, 8f)
                horizontalLineTo(216f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                verticalLineTo(96f)
                arcTo(8f, 8f, 0f, false, false, 216f, 88f)
                close()
            }
        }.build()
        return _ExcludeSquare!!
    }

@Suppress("ObjectPropertyName")
private var _ExcludeSquare: ImageVector? = null
