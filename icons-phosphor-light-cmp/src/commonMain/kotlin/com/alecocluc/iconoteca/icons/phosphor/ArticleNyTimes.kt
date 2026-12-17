package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.ArticleNyTimes: ImageVector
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
                moveTo(154f, 104f)
                arcToRelative(6f, 6f, 0f, false, true, 6f, -6f)
                horizontalLineToRelative(80f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, 12f)
                horizontalLineTo(160f)
                arcTo(6f, 6f, 0f, false, true, 154f, 104f)
                close()
                moveToRelative(86f, 26f)
                horizontalLineTo(160f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineToRelative(80f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                close()
                moveToRelative(0f, 32f)
                horizontalLineTo(160f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineToRelative(80f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                close()
                moveToRelative(0f, 32f)
                horizontalLineTo(72f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineTo(240f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                close()
                moveTo(80f, 174f)
                arcTo(53.94f, 53.94f, 0f, false, true, 30.6f, 98.26f)
                arcTo(26f, 26f, 0f, false, true, 44f, 50f)
                arcToRelative(6f, 6f, 0f, false, true, 2.91f, 0.75f)
                lineToRelative(70.52f, 39.18f)
                arcTo(14f, 14f, 0f, false, false, 116f, 62f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                arcToRelative(26f, 26f, 0f, false, true, 0f, 52f)
                arcToRelative(6f, 6f, 0f, false, true, -2.91f, -0.75f)
                lineTo(72.46f, 78.67f)
                arcTo(42f, 42f, 0f, false, false, 74f, 161.56f)
                verticalLineTo(120f)
                arcToRelative(6f, 6f, 0f, false, true, 12f, 0f)
                verticalLineToRelative(41.56f)
                arcTo(42.06f, 42.06f, 0f, false, false, 119.61f, 134f)
                arcToRelative(6f, 6f, 0f, false, true, 11.32f, 4f)
                arcTo(54.11f, 54.11f, 0f, false, true, 80f, 174f)
                close()
                moveTo(36.64f, 87.9f)
                arcTo(54.29f, 54.29f, 0f, false, true, 58.05f, 70.67f)
                lineToRelative(-15.48f, -8.6f)
                arcTo(14f, 14f, 0f, false, false, 36.64f, 87.9f)
                close()
            }
        }.build()
        return _ArticleNyTimes!!
    }

@Suppress("ObjectPropertyName")
private var _ArticleNyTimes: ImageVector? = null
