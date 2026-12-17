package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.ArticleMedium: ImageVector
    get() {
        if (_ArticleMedium != null) {
            return _ArticleMedium!!
        }
        _ArticleMedium = ImageVector.Builder(
            name = "ArticleMedium",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(52f, 136f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(24f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                horizontalLineTo(36f)
                verticalLineTo(60f)
                horizontalLineTo(24f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                horizontalLineTo(40f)
                arcToRelative(4f, 4f, 0f, false, true, 3.39f, 1.87f)
                lineTo(80f, 112.45f)
                lineToRelative(36.61f, -58.57f)
                arcTo(4f, 4f, 0f, false, true, 120f, 52f)
                horizontalLineToRelative(16f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, 8f)
                horizontalLineTo(124f)
                verticalLineToRelative(72f)
                horizontalLineToRelative(12f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, 8f)
                horizontalLineTo(112f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                horizontalLineToRelative(4f)
                verticalLineTo(70f)
                lineTo(83.39f, 122.12f)
                arcToRelative(4f, 4f, 0f, false, true, -6.78f, 0f)
                lineTo(44f, 70f)
                verticalLineTo(132f)
                horizontalLineToRelative(4f)
                arcTo(4f, 4f, 0f, false, true, 52f, 136f)
                close()
                moveToRelative(116f, -28f)
                horizontalLineToRelative(72f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                horizontalLineTo(168f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                close()
                moveToRelative(72f, 24f)
                horizontalLineTo(168f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineToRelative(72f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                close()
                moveToRelative(0f, 32f)
                horizontalLineTo(72f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineTo(240f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                close()
                moveToRelative(0f, 32f)
                horizontalLineTo(72f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineTo(240f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                close()
            }
        }.build()
        return _ArticleMedium!!
    }

@Suppress("ObjectPropertyName")
private var _ArticleMedium: ImageVector? = null
