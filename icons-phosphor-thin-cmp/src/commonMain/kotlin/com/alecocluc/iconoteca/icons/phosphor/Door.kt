package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Door: ImageVector
    get() {
        if (_Door != null) {
            return _Door!!
        }
        _Door = ImageVector.Builder(
            name = "Door",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(232f, 220f)
                horizontalLineTo(204f)
                verticalLineTo(40f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, -12f)
                horizontalLineTo(64f)
                arcTo(12f, 12f, 0f, false, false, 52f, 40f)
                verticalLineTo(220f)
                horizontalLineTo(24f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineTo(232f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                close()
                moveTo(60f, 40f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineTo(192f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                verticalLineTo(220f)
                horizontalLineTo(60f)
                close()
                moveToRelative(104f, 92f)
                arcToRelative(8f, 8f, 0f, true, true, -8f, -8f)
                arcTo(8f, 8f, 0f, false, true, 164f, 132f)
                close()
            }
        }.build()
        return _Door!!
    }

@Suppress("ObjectPropertyName")
private var _Door: ImageVector? = null
