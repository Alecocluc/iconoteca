package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.ArticleNyTimes: ImageVector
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
                moveTo(156f, 104f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineToRelative(80f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, 8f)
                horizontalLineTo(160f)
                arcTo(4f, 4f, 0f, false, true, 156f, 104f)
                close()
                moveToRelative(84f, 28f)
                horizontalLineTo(160f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineToRelative(80f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                close()
                moveToRelative(0f, 32f)
                horizontalLineTo(160f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineToRelative(80f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                close()
                moveToRelative(0f, 32f)
                horizontalLineTo(72f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineTo(240f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                close()
                moveTo(80f, 172f)
                arcTo(51.94f, 51.94f, 0f, false, true, 33.2f, 97.41f)
                arcTo(24f, 24f, 0f, false, true, 44f, 52f)
                arcToRelative(4f, 4f, 0f, false, true, 1.94f, 0.5f)
                lineTo(117f, 92f)
                arcToRelative(16f, 16f, 0f, false, false, -1f, -32f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                arcToRelative(24f, 24f, 0f, false, true, 0f, 48f)
                arcToRelative(4f, 4f, 0f, false, true, -1.94f, -0.5f)
                lineTo(72.83f, 76.59f)
                arcTo(44f, 44f, 0f, false, false, 76f, 163.81f)
                verticalLineTo(120f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                verticalLineToRelative(43.81f)
                arcToRelative(44.1f, 44.1f, 0f, false, false, 37.5f, -29.14f)
                arcToRelative(4f, 4f, 0f, false, true, 7.54f, 2.66f)
                arcTo(52.09f, 52.09f, 0f, false, true, 80f, 172f)
                close()
                moveTo(37.24f, 90.5f)
                arcTo(52.1f, 52.1f, 0f, false, true, 62.7f, 71f)
                lineTo(43f, 60f)
                arcTo(16f, 16f, 0f, false, false, 37.24f, 90.5f)
                close()
            }
        }.build()
        return _ArticleNyTimes!!
    }

@Suppress("ObjectPropertyName")
private var _ArticleNyTimes: ImageVector? = null
