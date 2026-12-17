package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.ArticleMedium: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(240f, 104f)
                verticalLineToRelative(96f)
                horizontalLineTo(72f)
                verticalLineTo(168f)
                horizontalLineToRelative(96f)
                verticalLineTo(104f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(56f, 136f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(24f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineToRelative(8f)
                verticalLineTo(64f)
                horizontalLineTo(24f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineTo(40f)
                verticalLineToRelative(0f)
                arcToRelative(8f, 8f, 0f, false, true, 6.78f, 3.74f)
                lineTo(80f, 104.91f)
                lineToRelative(33.22f, -53.15f)
                arcTo(8f, 8f, 0f, false, true, 120f, 48f)
                verticalLineToRelative(0f)
                horizontalLineToRelative(16f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                horizontalLineToRelative(-8f)
                verticalLineToRelative(64f)
                horizontalLineToRelative(8f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                horizontalLineTo(112f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                verticalLineTo(83.89f)
                lineTo(86.78f, 124.24f)
                arcToRelative(8f, 8f, 0f, false, true, -13.56f, 0f)
                lineTo(48f, 83.89f)
                verticalLineTo(128f)
                arcTo(8f, 8f, 0f, false, true, 56f, 136f)
                close()
                moveToRelative(112f, -24f)
                horizontalLineToRelative(72f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                horizontalLineTo(168f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                close()
                moveToRelative(72f, 16f)
                horizontalLineTo(168f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineToRelative(72f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                close()
                moveToRelative(0f, 32f)
                horizontalLineTo(72f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineTo(240f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                close()
                moveToRelative(0f, 32f)
                horizontalLineTo(72f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineTo(240f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                close()
            }
        }.build()
        return _ArticleMedium!!
    }

@Suppress("ObjectPropertyName")
private var _ArticleMedium: ImageVector? = null
