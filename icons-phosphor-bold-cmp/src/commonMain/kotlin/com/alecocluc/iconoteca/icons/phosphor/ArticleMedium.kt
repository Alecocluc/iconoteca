package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.ArticleMedium: ImageVector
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
                moveTo(60f, 132f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, 12f)
                horizontalLineTo(24f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -24f)
                horizontalLineToRelative(4f)
                verticalLineTo(64f)
                horizontalLineTo(24f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -24f)
                horizontalLineTo(40f)
                arcToRelative(12f, 12f, 0f, false, true, 10.18f, 5.63f)
                lineTo(80f, 93.36f)
                lineToRelative(29.82f, -47.72f)
                arcTo(12f, 12f, 0f, false, true, 120f, 40f)
                horizontalLineToRelative(16f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, 24f)
                horizontalLineToRelative(-4f)
                verticalLineToRelative(56f)
                horizontalLineToRelative(4f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, 24f)
                horizontalLineTo(112f)
                arcToRelative(12f, 12f, 0f, false, true, -4f, -23.3f)
                verticalLineTo(93.84f)
                lineTo(90.18f, 122.36f)
                arcToRelative(12f, 12f, 0f, false, true, -20.36f, 0f)
                lineTo(52f, 93.84f)
                verticalLineTo(120.7f)
                arcTo(12f, 12f, 0f, false, true, 60f, 132f)
                close()
                moveToRelative(116f, -28f)
                horizontalLineToRelative(64f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                horizontalLineTo(176f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                close()
                moveToRelative(64f, 16f)
                horizontalLineTo(176f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineToRelative(64f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                close()
                moveToRelative(0f, 40f)
                horizontalLineTo(72f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineTo(240f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                close()
                moveToRelative(0f, 40f)
                horizontalLineTo(72f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineTo(240f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                close()
            }
        }.build()
        return _ArticleMedium!!
    }

@Suppress("ObjectPropertyName")
private var _ArticleMedium: ImageVector? = null
