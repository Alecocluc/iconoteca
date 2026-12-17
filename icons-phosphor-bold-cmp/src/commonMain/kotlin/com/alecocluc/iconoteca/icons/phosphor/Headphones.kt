package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Headphones: ImageVector
    get() {
        if (_Headphones != null) {
            return _Headphones!!
        }
        _Headphones = ImageVector.Builder(
            name = "Headphones",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(204.73f, 59.85f)
                arcTo(108.07f, 108.07f, 0f, false, false, 20f, 136f)
                verticalLineToRelative(56f)
                arcToRelative(28f, 28f, 0f, false, false, 28f, 28f)
                horizontalLineTo(64f)
                arcToRelative(28f, 28f, 0f, false, false, 28f, -28f)
                verticalLineTo(152f)
                arcToRelative(28f, 28f, 0f, false, false, -28f, -28f)
                horizontalLineTo(44.84f)
                arcTo(84.05f, 84.05f, 0f, false, true, 128f, 52f)
                horizontalLineToRelative(0.64f)
                arcToRelative(83.7f, 83.7f, 0f, false, true, 82.52f, 72f)
                horizontalLineTo(192f)
                arcToRelative(28f, 28f, 0f, false, false, -28f, 28f)
                verticalLineToRelative(40f)
                arcToRelative(28f, 28f, 0f, false, false, 28f, 28f)
                horizontalLineToRelative(16f)
                arcToRelative(28f, 28f, 0f, false, false, 28f, -28f)
                verticalLineTo(136f)
                arcTo(107.34f, 107.34f, 0f, false, false, 204.73f, 59.85f)
                close()
                moveTo(64f, 148f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                verticalLineToRelative(40f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(48f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(148f)
                close()
                moveToRelative(148f, 44f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(192f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(152f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineToRelative(20f)
                close()
            }
        }.build()
        return _Headphones!!
    }

@Suppress("ObjectPropertyName")
private var _Headphones: ImageVector? = null
