package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.ArticleNyTimes: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(240f, 104f)
                verticalLineToRelative(96f)
                horizontalLineTo(160f)
                verticalLineTo(104f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(152f, 104f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineToRelative(80f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                horizontalLineTo(160f)
                arcTo(8f, 8f, 0f, false, true, 152f, 104f)
                close()
                moveToRelative(88f, 24f)
                horizontalLineTo(160f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineToRelative(80f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                close()
                moveToRelative(0f, 32f)
                horizontalLineTo(160f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineToRelative(80f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                close()
                moveToRelative(0f, 32f)
                horizontalLineTo(72f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineTo(240f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                close()
                moveTo(80f, 176f)
                arcToRelative(56.06f, 56.06f, 0f, false, true, -56f, -56f)
                arcToRelative(55.49f, 55.49f, 0f, false, true, 4.11f, -21f)
                arcTo(28f, 28f, 0f, false, true, 44f, 48f)
                arcToRelative(8f, 8f, 0f, false, true, 3.89f, 1f)
                lineToRelative(69.93f, 38.85f)
                arcTo(12f, 12f, 0f, false, false, 116f, 64f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                arcToRelative(28f, 28f, 0f, false, true, 0f, 56f)
                arcToRelative(8f, 8f, 0f, false, true, -3.89f, -1f)
                lineToRelative(-40f, -22.21f)
                arcTo(40f, 40f, 0f, false, false, 72f, 159.2f)
                verticalLineTo(120f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                verticalLineToRelative(39.19f)
                arcToRelative(40.09f, 40.09f, 0f, false, false, 29.73f, -25.86f)
                arcToRelative(8f, 8f, 0f, false, true, 15.08f, 5.34f)
                arcTo(56.09f, 56.09f, 0f, false, true, 80f, 176f)
                close()
                moveTo(36.23f, 85.14f)
                arcToRelative(56.33f, 56.33f, 0f, false, true, 17.5f, -14.58f)
                lineTo(42.18f, 64.14f)
                arcToRelative(12f, 12f, 0f, false, false, -6f, 21f)
                close()
            }
        }.build()
        return _ArticleNyTimes!!
    }

@Suppress("ObjectPropertyName")
private var _ArticleNyTimes: ImageVector? = null
