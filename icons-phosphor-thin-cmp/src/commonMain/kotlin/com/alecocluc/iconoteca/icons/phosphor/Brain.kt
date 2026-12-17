package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Brain: ImageVector
    get() {
        if (_Brain != null) {
            return _Brain!!
        }
        _Brain = ImageVector.Builder(
            name = "Brain",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(244f, 124f)
                arcToRelative(52.1f, 52.1f, 0f, false, false, -32f, -48f)
                verticalLineTo(72f)
                arcToRelative(44f, 44f, 0f, false, false, -84f, -18.3f)
                arcTo(44f, 44f, 0f, false, false, 44f, 72f)
                verticalLineToRelative(4f)
                arcToRelative(52f, 52f, 0f, false, false, 0f, 96f)
                verticalLineToRelative(4f)
                arcToRelative(44f, 44f, 0f, false, false, 84f, 18.3f)
                arcTo(44f, 44f, 0f, false, false, 212f, 176f)
                verticalLineToRelative(-4f)
                arcTo(52.07f, 52.07f, 0f, false, false, 244f, 124f)
                close()
                moveTo(88f, 212f)
                arcToRelative(36f, 36f, 0f, false, true, -36f, -36f)
                verticalLineToRelative(-1.41f)
                arcTo(52.13f, 52.13f, 0f, false, false, 64f, 176f)
                horizontalLineToRelative(8f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                horizontalLineTo(64f)
                arcTo(44f, 44f, 0f, false, true, 49.33f, 82.5f)
                arcTo(4f, 4f, 0f, false, false, 52f, 78.73f)
                verticalLineTo(72f)
                arcToRelative(36f, 36f, 0f, false, true, 72f, 0f)
                verticalLineToRelative(78.75f)
                arcTo(44f, 44f, 0f, false, false, 88f, 132f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                arcToRelative(36f, 36f, 0f, false, true, 0f, 72f)
                close()
                moveToRelative(104f, -44f)
                horizontalLineToRelative(-8f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineToRelative(8f)
                arcToRelative(52.13f, 52.13f, 0f, false, false, 12f, -1.41f)
                verticalLineTo(176f)
                arcToRelative(36f, 36f, 0f, true, true, -36f, -36f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                arcToRelative(44f, 44f, 0f, false, false, -36f, 18.75f)
                verticalLineTo(72f)
                arcToRelative(36f, 36f, 0f, false, true, 72f, 0f)
                verticalLineToRelative(6.73f)
                arcToRelative(4f, 4f, 0f, false, false, 2.67f, 3.77f)
                arcTo(44f, 44f, 0f, false, true, 192f, 168f)
                close()
                moveToRelative(12f, -56f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineToRelative(-4f)
                arcToRelative(32f, 32f, 0f, false, true, -32f, -32f)
                verticalLineTo(80f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                verticalLineToRelative(4f)
                arcToRelative(24f, 24f, 0f, false, false, 24f, 24f)
                horizontalLineToRelative(4f)
                arcTo(4f, 4f, 0f, false, true, 204f, 112f)
                close()
                moveTo(92f, 84f)
                arcToRelative(32f, 32f, 0f, false, true, -32f, 32f)
                horizontalLineTo(56f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                horizontalLineToRelative(4f)
                arcTo(24f, 24f, 0f, false, false, 84f, 84f)
                verticalLineTo(80f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                close()
            }
        }.build()
        return _Brain!!
    }

@Suppress("ObjectPropertyName")
private var _Brain: ImageVector? = null
