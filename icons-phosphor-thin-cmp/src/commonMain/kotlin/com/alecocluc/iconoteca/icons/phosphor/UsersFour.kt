package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.UsersFour: ImageVector
    get() {
        if (_UsersFour != null) {
            return _UsersFour!!
        }
        _UsersFour = ImageVector.Builder(
            name = "UsersFour",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(29.6f, 123.2f)
                arcToRelative(4f, 4f, 0f, false, false, 5.6f, -0.8f)
                arcToRelative(56f, 56f, 0f, false, true, 89.6f, 0f)
                arcToRelative(3.93f, 3.93f, 0f, false, false, 6.38f, 0f)
                horizontalLineToRelative(0f)
                arcToRelative(56f, 56f, 0f, false, true, 89.6f, 0f)
                arcToRelative(4f, 4f, 0f, true, false, 6.4f, -4.8f)
                arcToRelative(63.55f, 63.55f, 0f, false, false, -32.5f, -22.85f)
                arcToRelative(36f, 36f, 0f, true, false, -37.4f, 0f)
                arcToRelative(63.39f, 63.39f, 0f, false, false, -29.3f, 19f)
                arcToRelative(63.34f, 63.34f, 0f, false, false, -29.3f, -19f)
                arcToRelative(36f, 36f, 0f, true, false, -37.4f, 0f)
                arcTo(63.61f, 63.61f, 0f, false, false, 28.8f, 117.6f)
                arcTo(4f, 4f, 0f, false, false, 29.6f, 123.2f)
                close()
                moveTo(148f, 64f)
                arcToRelative(28f, 28f, 0f, true, true, 28f, 28f)
                arcTo(28f, 28f, 0f, false, true, 148f, 64f)
                close()
                moveTo(52f, 64f)
                arcTo(28f, 28f, 0f, true, true, 80f, 92f)
                arcTo(28f, 28f, 0f, false, true, 52f, 64f)
                close()
                moveTo(194.7f, 198.75f)
                arcToRelative(36f, 36f, 0f, true, false, -37.4f, 0f)
                arcTo(63.39f, 63.39f, 0f, false, false, 128f, 217.7f)
                arcToRelative(63.34f, 63.34f, 0f, false, false, -29.3f, -18.95f)
                arcToRelative(36f, 36f, 0f, true, false, -37.4f, 0f)
                arcTo(63.61f, 63.61f, 0f, false, false, 28.8f, 221.6f)
                arcToRelative(4f, 4f, 0f, false, false, 6.4f, 4.8f)
                arcToRelative(56f, 56f, 0f, false, true, 89.6f, 0f)
                arcToRelative(3.93f, 3.93f, 0f, false, false, 6.38f, 0f)
                horizontalLineToRelative(0f)
                arcToRelative(56f, 56f, 0f, false, true, 89.6f, 0f)
                arcToRelative(4f, 4f, 0f, false, false, 6.4f, -4.8f)
                arcTo(63.55f, 63.55f, 0f, false, false, 194.7f, 198.75f)
                close()
                moveTo(52f, 168f)
                arcToRelative(28f, 28f, 0f, true, true, 28f, 28f)
                arcTo(28f, 28f, 0f, false, true, 52f, 168f)
                close()
                moveToRelative(96f, 0f)
                arcToRelative(28f, 28f, 0f, true, true, 28f, 28f)
                arcTo(28f, 28f, 0f, false, true, 148f, 168f)
                close()
            }
        }.build()
        return _UsersFour!!
    }

@Suppress("ObjectPropertyName")
private var _UsersFour: ImageVector? = null
