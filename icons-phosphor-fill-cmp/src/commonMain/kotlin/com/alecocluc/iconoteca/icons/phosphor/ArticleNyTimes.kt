package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.ArticleNyTimes: ImageVector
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
                moveTo(248f, 96f)
                verticalLineToRelative(16f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(160f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                verticalLineTo(96f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineToRelative(80f)
                arcTo(8f, 8f, 0f, false, true, 248f, 96f)
                close()
                moveToRelative(-8f, 40f)
                horizontalLineTo(160f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineToRelative(16f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, 8f)
                horizontalLineToRelative(80f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                verticalLineTo(144f)
                arcTo(8f, 8f, 0f, false, false, 240f, 136f)
                close()
                moveToRelative(0f, 48f)
                horizontalLineTo(72f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineToRelative(16f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, 8f)
                horizontalLineTo(240f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                verticalLineTo(192f)
                arcTo(8f, 8f, 0f, false, false, 240f, 184f)
                close()
                moveTo(80f, 168f)
                arcToRelative(56.06f, 56.06f, 0f, false, true, -56f, -56f)
                arcToRelative(55.49f, 55.49f, 0f, false, true, 4.11f, -21f)
                arcTo(28f, 28f, 0f, false, true, 44f, 40f)
                arcToRelative(8f, 8f, 0f, false, true, 3.89f, 1f)
                lineToRelative(69.93f, 38.85f)
                arcTo(12f, 12f, 0f, false, false, 116f, 56f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                arcToRelative(28f, 28f, 0f, false, true, 0f, 56f)
                arcToRelative(8f, 8f, 0f, false, true, -3.89f, -1f)
                lineToRelative(-40f, -22.21f)
                arcTo(40f, 40f, 0f, false, false, 72f, 151.2f)
                verticalLineTo(112f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                verticalLineToRelative(39.19f)
                arcToRelative(40.09f, 40.09f, 0f, false, false, 29.73f, -25.86f)
                arcToRelative(8f, 8f, 0f, false, true, 15.08f, 5.34f)
                arcTo(56.09f, 56.09f, 0f, false, true, 80f, 168f)
                close()
                moveTo(36.23f, 77.14f)
                arcToRelative(56.33f, 56.33f, 0f, false, true, 17.5f, -14.58f)
                lineTo(42.18f, 56.14f)
                arcToRelative(12f, 12f, 0f, false, false, -6f, 21f)
                close()
            }
        }.build()
        return _ArticleNyTimes!!
    }

@Suppress("ObjectPropertyName")
private var _ArticleNyTimes: ImageVector? = null
