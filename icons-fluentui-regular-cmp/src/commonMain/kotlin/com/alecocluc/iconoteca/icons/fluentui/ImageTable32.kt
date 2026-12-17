package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ImageTable32: ImageVector
    get() {
        if (_ImageTable32 != null) {
            return _ImageTable32!!
        }
        _ImageTable32 = ImageVector.Builder(
            name = "ImageTable32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17f, 13f)
                arcToRelative(2f, 2f, 0f, true, true, 4f, 0f)
                arcToRelative(2f, 2f, 0f, false, true, -4f, 0f)
                close()
                moveTo(3f, 7.5f)
                arcTo(4.5f, 4.5f, 0f, false, true, 7.5f, 3f)
                horizontalLineToRelative(17f)
                arcTo(4.5f, 4.5f, 0f, false, true, 29f, 7.5f)
                verticalLineToRelative(17f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -4.5f, 4.5f)
                horizontalLineToRelative(-17f)
                arcTo(4.5f, 4.5f, 0f, false, true, 3f, 24.5f)
                verticalLineToRelative(-17f)
                close()
                moveTo(7.5f, 5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 5f, 7.5f)
                verticalLineTo(8f)
                horizontalLineToRelative(3f)
                verticalLineTo(5f)
                horizontalLineToRelative(-0.5f)
                close()
                moveTo(10f, 5f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(12f)
                verticalLineTo(5f)
                horizontalLineTo(10f)
                close()
                moveToRelative(14f, 0f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(-0.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 24.5f, 5f)
                horizontalLineTo(24f)
                close()
                moveToRelative(3f, 5f)
                horizontalLineToRelative(-3f)
                verticalLineToRelative(12f)
                horizontalLineToRelative(3f)
                verticalLineTo(10f)
                close()
                moveToRelative(0f, 14f)
                horizontalLineToRelative(-3f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(0.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineTo(24f)
                close()
                moveToRelative(-5f, 3f)
                verticalLineToRelative(-3f)
                horizontalLineTo(10f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(12f)
                close()
                moveTo(8f, 27f)
                verticalLineToRelative(-3f)
                horizontalLineTo(5f)
                verticalLineToRelative(0.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 7.5f, 27f)
                horizontalLineTo(8f)
                close()
                moveToRelative(-3f, -5f)
                horizontalLineToRelative(3f)
                verticalLineTo(10f)
                horizontalLineTo(5f)
                verticalLineToRelative(12f)
                close()
                moveToRelative(5f, -1.54f)
                lineToRelative(4.23f, -4.23f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 3.54f, 0f)
                lineTo(22f, 20.46f)
                verticalLineTo(10f)
                horizontalLineTo(10f)
                verticalLineToRelative(10.46f)
                close()
                moveTo(20.7f, 22f)
                lineToRelative(-4.35f, -4.35f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0f)
                lineTo(11.29f, 22f)
                horizontalLineToRelative(9.42f)
                close()
            }
        }.build()
        return _ImageTable32!!
    }

@Suppress("ObjectPropertyName")
private var _ImageTable32: ImageVector? = null
