package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.PlusSquare: ImageVector
    get() {
        if (_PlusSquare != null) {
            return _PlusSquare!!
        }
        _PlusSquare = ImageVector.Builder(
            name = "PlusSquare",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(208f, 28f)
                horizontalLineTo(48f)
                arcTo(20f, 20f, 0f, false, false, 28f, 48f)
                verticalLineTo(208f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineTo(208f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(48f)
                arcTo(20f, 20f, 0f, false, false, 208f, 28f)
                close()
                moveToRelative(-4f, 176f)
                horizontalLineTo(52f)
                verticalLineTo(52f)
                horizontalLineTo(204f)
                close()
                moveTo(76f, 128f)
                arcToRelative(12f, 12f, 0f, false, true, 12f, -12f)
                horizontalLineToRelative(28f)
                verticalLineTo(88f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                verticalLineToRelative(28f)
                horizontalLineToRelative(28f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, 24f)
                horizontalLineTo(140f)
                verticalLineToRelative(28f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                verticalLineTo(140f)
                horizontalLineTo(88f)
                arcTo(12f, 12f, 0f, false, true, 76f, 128f)
                close()
            }
        }.build()
        return _PlusSquare!!
    }

@Suppress("ObjectPropertyName")
private var _PlusSquare: ImageVector? = null
