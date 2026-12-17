package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ImageTable16: ImageVector
    get() {
        if (_ImageTable16 != null) {
            return _ImageTable16!!
        }
        _ImageTable16 = ImageVector.Builder(
            name = "ImageTable16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 7f)
                arcToRelative(1f, 1f, 0f, true, true, 2f, 0f)
                arcToRelative(1f, 1f, 0f, false, true, -2f, 0f)
                close()
                moveTo(2f, 4.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4.5f, 2f)
                horizontalLineToRelative(7f)
                arcTo(2.5f, 2.5f, 0f, false, true, 14f, 4.5f)
                verticalLineToRelative(7f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineToRelative(-7f)
                arcTo(2.5f, 2.5f, 0f, false, true, 2f, 11.5f)
                verticalLineToRelative(-7f)
                close()
                moveTo(3f, 5f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(1f)
                verticalLineTo(5f)
                horizontalLineTo(3f)
                close()
                moveToRelative(2f, -1f)
                horizontalLineToRelative(6f)
                verticalLineTo(3f)
                horizontalLineTo(5f)
                verticalLineToRelative(1f)
                close()
                moveToRelative(-1f, -0.91f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -0.91f, 0.91f)
                horizontalLineTo(4f)
                verticalLineToRelative(-0.91f)
                close()
                moveToRelative(8f, 0f)
                verticalLineTo(4f)
                horizontalLineToRelative(0.91f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -0.91f, -0.91f)
                close()
                moveTo(13f, 5f)
                horizontalLineToRelative(-1f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(1f)
                verticalLineTo(5f)
                close()
                moveToRelative(-0.09f, 7f)
                horizontalLineTo(12f)
                verticalLineToRelative(0.91f)
                curveToRelative(0.43f, -0.15f, 0.76f, -0.48f, 0.91f, -0.91f)
                close()
                moveTo(11f, 13f)
                verticalLineToRelative(-1f)
                horizontalLineTo(5f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(6f)
                close()
                moveToRelative(-7f, -0.09f)
                verticalLineTo(12f)
                horizontalLineToRelative(-0.91f)
                curveToRelative(0.15f, 0.43f, 0.48f, 0.76f, 0.91f, 0.91f)
                close()
                moveTo(5f, 5f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(0.3f)
                lineToRelative(1.5f, -1.5f)
                arcToRelative(1.7f, 1.7f, 0f, false, true, 2.4f, 0f)
                lineToRelative(1.5f, 1.5f)
                horizontalLineToRelative(0.3f)
                verticalLineTo(5f)
                horizontalLineTo(5f)
                close()
                moveToRelative(4.29f, 6f)
                lineToRelative(-0.8f, -0.8f)
                arcToRelative(0.7f, 0.7f, 0f, false, false, -0.98f, 0f)
                lineToRelative(-0.8f, 0.8f)
                horizontalLineToRelative(2.58f)
                close()
            }
        }.build()
        return _ImageTable16!!
    }

@Suppress("ObjectPropertyName")
private var _ImageTable16: ImageVector? = null
