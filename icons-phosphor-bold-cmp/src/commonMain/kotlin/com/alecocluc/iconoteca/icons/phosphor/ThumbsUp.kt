package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.ThumbsUp: ImageVector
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
                moveTo(237f, 77.47f)
                arcTo(28f, 28f, 0f, false, false, 216f, 68f)
                horizontalLineTo(164f)
                verticalLineTo(56f)
                arcToRelative(44.05f, 44.05f, 0f, false, false, -44f, -44f)
                arcToRelative(12f, 12f, 0f, false, false, -10.73f, 6.63f)
                lineTo(72.58f, 92f)
                horizontalLineTo(32f)
                arcToRelative(20f, 20f, 0f, false, false, -20f, 20f)
                verticalLineToRelative(88f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineTo(204f)
                arcToRelative(28f, 28f, 0f, false, false, 27.78f, -24.53f)
                lineToRelative(12f, -96f)
                arcTo(28f, 28f, 0f, false, false, 237f, 77.47f)
                close()
                moveTo(36f, 116f)
                horizontalLineTo(68f)
                verticalLineToRelative(80f)
                horizontalLineTo(36f)
                close()
                moveTo(220f, 96.5f)
                lineToRelative(-12f, 96f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 3.5f)
                horizontalLineTo(92f)
                verticalLineTo(106.83f)
                lineTo(126.82f, 37.2f)
                arcTo(20f, 20f, 0f, false, true, 140f, 56f)
                verticalLineTo(80f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineToRelative(64f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4.5f)
                close()
            }
        }.build()
        return _ThumbsUp!!
    }

@Suppress("ObjectPropertyName")
private var _ThumbsUp: ImageVector? = null
