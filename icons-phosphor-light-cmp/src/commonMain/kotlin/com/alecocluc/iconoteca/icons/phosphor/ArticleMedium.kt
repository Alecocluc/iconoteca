package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.ArticleMedium: ImageVector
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
                moveTo(54f, 136f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, 6f)
                horizontalLineTo(24f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineTo(34f)
                verticalLineTo(62f)
                horizontalLineTo(24f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineTo(40f)
                verticalLineToRelative(0f)
                arcToRelative(6f, 6f, 0f, false, true, 5.09f, 2.8f)
                lineTo(80f, 108.68f)
                lineToRelative(34.91f, -55.86f)
                arcTo(6f, 6f, 0f, false, true, 120f, 50f)
                verticalLineToRelative(0f)
                horizontalLineToRelative(16f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, 12f)
                horizontalLineTo(126f)
                verticalLineToRelative(68f)
                horizontalLineToRelative(10f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, 12f)
                horizontalLineTo(112f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineToRelative(2f)
                verticalLineTo(76.92f)
                lineTo(85.09f, 123.18f)
                arcToRelative(6f, 6f, 0f, false, true, -10.18f, 0f)
                lineTo(46f, 76.92f)
                verticalLineTo(130f)
                horizontalLineToRelative(2f)
                arcTo(6f, 6f, 0f, false, true, 54f, 136f)
                close()
                moveToRelative(114f, -26f)
                horizontalLineToRelative(72f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                horizontalLineTo(168f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                close()
                moveToRelative(72f, 20f)
                horizontalLineTo(168f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineToRelative(72f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                close()
                moveToRelative(0f, 32f)
                horizontalLineTo(72f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineTo(240f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                close()
                moveToRelative(0f, 32f)
                horizontalLineTo(72f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineTo(240f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                close()
            }
        }.build()
        return _ArticleMedium!!
    }

@Suppress("ObjectPropertyName")
private var _ArticleMedium: ImageVector? = null
