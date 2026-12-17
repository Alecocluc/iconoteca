package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Video: ImageVector
    get() {
        if (_Video != null) {
            return _Video!!
        }
        _Video = ImageVector.Builder(
            name = "Video",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(162.22f, 108.67f)
                lineToRelative(-48f, -32f)
                arcTo(4f, 4f, 0f, false, false, 108f, 80f)
                verticalLineToRelative(64f)
                arcToRelative(4f, 4f, 0f, false, false, 2.11f, 3.53f)
                arcToRelative(4f, 4f, 0f, false, false, 4.11f, -0.2f)
                lineToRelative(48f, -32f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -6.66f)
                close()
                moveTo(116f, 136.53f)
                verticalLineTo(87.47f)
                lineTo(152.79f, 112f)
                close()
                moveTo(216f, 44f)
                horizontalLineTo(40f)
                arcTo(12f, 12f, 0f, false, false, 28f, 56f)
                verticalLineTo(168f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineTo(216f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(56f)
                arcTo(12f, 12f, 0f, false, false, 216f, 44f)
                close()
                moveToRelative(4f, 124f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(40f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(56f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineTo(216f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                close()
                moveToRelative(8f, 40f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(32f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                horizontalLineTo(224f)
                arcTo(4f, 4f, 0f, false, true, 228f, 208f)
                close()
            }
        }.build()
        return _Video!!
    }

@Suppress("ObjectPropertyName")
private var _Video: ImageVector? = null
