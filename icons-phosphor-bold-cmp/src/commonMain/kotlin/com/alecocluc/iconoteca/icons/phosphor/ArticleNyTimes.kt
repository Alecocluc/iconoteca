package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.ArticleNyTimes: ImageVector
    get() {
        if (_ArticleNyTimes != null) {
            return _ArticleNyTimes!!
        }
        _ArticleNyTimes = ImageVector.Builder(
            name = "ArticleNyTimes",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(152f, 124f)
                arcToRelative(12f, 12f, 0f, false, true, 12f, -12f)
                horizontalLineToRelative(76f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, 24f)
                horizontalLineTo(164f)
                arcTo(12f, 12f, 0f, false, true, 152f, 124f)
                close()
                moveToRelative(88f, 28f)
                horizontalLineTo(164f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineToRelative(76f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                close()
                moveToRelative(0f, 40f)
                horizontalLineTo(72f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineTo(240f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                close()
                moveTo(80f, 180f)
                arcToRelative(60.07f, 60.07f, 0f, false, true, -60f, -60f)
                arcToRelative(59.42f, 59.42f, 0f, false, true, 3.32f, -19.59f)
                arcTo(32f, 32f, 0f, false, true, 44f, 44f)
                arcToRelative(12f, 12f, 0f, false, true, 5.83f, 1.51f)
                lineToRelative(68.6f, 38.11f)
                arcTo(8f, 8f, 0f, false, false, 116f, 68f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -24f)
                arcToRelative(32f, 32f, 0f, false, true, 0f, 64f)
                arcToRelative(12f, 12f, 0f, false, true, -5.83f, -1.51f)
                lineTo(71.51f, 85f)
                arcTo(36f, 36f, 0f, false, false, 68f, 153.94f)
                verticalLineTo(124f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                verticalLineToRelative(29.91f)
                arcTo(36f, 36f, 0f, false, false, 114f, 132f)
                arcToRelative(12f, 12f, 0f, false, true, 22.63f, 8f)
                arcTo(60.1f, 60.1f, 0f, false, true, 80f, 180f)
                close()
                moveTo(36.49f, 78.76f)
                arcToRelative(60f, 60f, 0f, false, true, 9.33f, -8f)
                lineToRelative(-4.25f, -2.36f)
                arcTo(8f, 8f, 0f, false, false, 36f, 76f)
                arcTo(8.22f, 8.22f, 0f, false, false, 36.49f, 78.76f)
                close()
            }
        }.build()
        return _ArticleNyTimes!!
    }

@Suppress("ObjectPropertyName")
private var _ArticleNyTimes: ImageVector? = null
