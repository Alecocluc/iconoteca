package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.ThumbsUp: ImageVector
    get() {
        if (_ThumbsUp != null) {
            return _ThumbsUp!!
        }
        _ThumbsUp = ImageVector.Builder(
            name = "ThumbsUp",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(231f, 82.76f)
                arcTo(20f, 20f, 0f, false, false, 216f, 76f)
                horizontalLineTo(156f)
                verticalLineTo(56f)
                arcToRelative(36f, 36f, 0f, false, false, -36f, -36f)
                arcToRelative(4f, 4f, 0f, false, false, -3.58f, 2.21f)
                lineTo(77.53f, 100f)
                horizontalLineTo(32f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, 12f)
                verticalLineToRelative(88f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineTo(204f)
                arcToRelative(20f, 20f, 0f, false, false, 19.85f, -17.52f)
                lineToRelative(12f, -96f)
                arcTo(20f, 20f, 0f, false, false, 231f, 82.76f)
                close()
                moveTo(76f, 204f)
                horizontalLineTo(32f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(112f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineTo(76f)
                close()
                moveTo(227.91f, 97.49f)
                lineToRelative(-12f, 96f)
                arcTo(12f, 12f, 0f, false, true, 204f, 204f)
                horizontalLineTo(84f)
                verticalLineTo(104.94f)
                lineTo(122.42f, 28.1f)
                arcTo(28f, 28f, 0f, false, true, 148f, 56f)
                verticalLineTo(80f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, 4f)
                horizontalLineToRelative(64f)
                arcToRelative(12f, 12f, 0f, false, true, 11.91f, 13.49f)
                close()
            }
        }.build()
        return _ThumbsUp!!
    }

@Suppress("ObjectPropertyName")
private var _ThumbsUp: ImageVector? = null
