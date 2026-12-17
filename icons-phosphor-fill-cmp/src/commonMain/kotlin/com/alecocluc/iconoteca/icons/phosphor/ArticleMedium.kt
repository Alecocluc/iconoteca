package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.ArticleMedium: ImageVector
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
                moveTo(56f, 144f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(24f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineToRelative(8f)
                verticalLineTo(72f)
                horizontalLineTo(24f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineTo(40f)
                verticalLineToRelative(0f)
                arcToRelative(8f, 8f, 0f, false, true, 6.78f, 3.74f)
                lineTo(80f, 112.91f)
                lineToRelative(33.22f, -53.15f)
                arcTo(8f, 8f, 0f, false, true, 120f, 56f)
                verticalLineToRelative(0f)
                horizontalLineToRelative(16f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                horizontalLineToRelative(-8f)
                verticalLineToRelative(64f)
                horizontalLineToRelative(8f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                horizontalLineTo(112f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                verticalLineTo(91.89f)
                lineTo(86.78f, 132.24f)
                arcToRelative(8f, 8f, 0f, false, true, -13.56f, 0f)
                lineTo(48f, 91.89f)
                verticalLineTo(136f)
                arcTo(8f, 8f, 0f, false, true, 56f, 144f)
                close()
                moveToRelative(184f, -24f)
                horizontalLineTo(168f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineToRelative(16f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, 8f)
                horizontalLineToRelative(72f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                verticalLineTo(128f)
                arcTo(8f, 8f, 0f, false, false, 240f, 120f)
                close()
                moveToRelative(0f, 48f)
                horizontalLineTo(72f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineToRelative(16f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, 8f)
                horizontalLineTo(240f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                verticalLineTo(176f)
                arcTo(8f, 8f, 0f, false, false, 240f, 168f)
                close()
                moveToRelative(0f, -96f)
                horizontalLineTo(168f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineTo(96f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, 8f)
                horizontalLineToRelative(72f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                verticalLineTo(80f)
                arcTo(8f, 8f, 0f, false, false, 240f, 72f)
                close()
            }
        }.build()
        return _ArticleMedium!!
    }

@Suppress("ObjectPropertyName")
private var _ArticleMedium: ImageVector? = null
