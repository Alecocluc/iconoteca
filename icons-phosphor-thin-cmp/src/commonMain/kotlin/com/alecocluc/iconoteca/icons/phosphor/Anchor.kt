package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Anchor: ImageVector
    get() {
        if (_Anchor != null) {
            return _Anchor!!
        }
        _Anchor = ImageVector.Builder(
            name = "Anchor",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(216f, 140f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                arcToRelative(44.05f, 44.05f, 0f, false, true, -44f, 44f)
                arcToRelative(44f, 44f, 0f, false, false, -36f, 18.73f)
                verticalLineTo(124f)
                horizontalLineToRelative(36f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                horizontalLineTo(132f)
                verticalLineTo(83.71f)
                arcToRelative(28f, 28f, 0f, true, false, -8f, 0f)
                verticalLineTo(116f)
                horizontalLineTo(88f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineToRelative(36f)
                verticalLineToRelative(82.73f)
                arcTo(44f, 44f, 0f, false, false, 88f, 188f)
                arcToRelative(44.05f, 44.05f, 0f, false, true, -44f, -44f)
                arcToRelative(4f, 4f, 0f, false, false, -8f, 0f)
                arcToRelative(52.06f, 52.06f, 0f, false, false, 52f, 52f)
                arcToRelative(36f, 36f, 0f, false, true, 36f, 36f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                arcToRelative(36f, 36f, 0f, false, true, 36f, -36f)
                arcToRelative(52.06f, 52.06f, 0f, false, false, 52f, -52f)
                arcTo(4f, 4f, 0f, false, false, 216f, 140f)
                close()
                moveTo(108f, 56f)
                arcToRelative(20f, 20f, 0f, true, true, 20f, 20f)
                arcTo(20f, 20f, 0f, false, true, 108f, 56f)
                close()
            }
        }.build()
        return _Anchor!!
    }

@Suppress("ObjectPropertyName")
private var _Anchor: ImageVector? = null
