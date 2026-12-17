package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.UniteSquare: ImageVector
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
                moveTo(224f, 96f)
                verticalLineTo(216f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(96f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                verticalLineTo(168f)
                horizontalLineTo(40f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                verticalLineTo(40f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineTo(160f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, 8f)
                verticalLineTo(88f)
                horizontalLineToRelative(48f)
                arcTo(8f, 8f, 0f, false, true, 224f, 96f)
                close()
            }
        }.build()
        return _UniteSquare!!
    }

@Suppress("ObjectPropertyName")
private var _UniteSquare: ImageVector? = null
