package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Copy: ImageVector
    get() {
        if (_Copy != null) {
            return _Copy!!
        }
        _Copy = ImageVector.Builder(
            name = "Copy",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(216f, 36f)
                horizontalLineTo(88f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineTo(84f)
                horizontalLineTo(40f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineTo(216f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, 4f)
                horizontalLineTo(168f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, -4f)
                verticalLineTo(172f)
                horizontalLineToRelative(44f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, -4f)
                verticalLineTo(40f)
                arcTo(4f, 4f, 0f, false, false, 216f, 36f)
                close()
                moveTo(164f, 212f)
                horizontalLineTo(44f)
                verticalLineTo(92f)
                horizontalLineTo(164f)
                close()
                moveToRelative(48f, -48f)
                horizontalLineTo(172f)
                verticalLineTo(88f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, -4f)
                horizontalLineTo(92f)
                verticalLineTo(44f)
                horizontalLineTo(212f)
                close()
            }
        }.build()
        return _Copy!!
    }

@Suppress("ObjectPropertyName")
private var _Copy: ImageVector? = null
