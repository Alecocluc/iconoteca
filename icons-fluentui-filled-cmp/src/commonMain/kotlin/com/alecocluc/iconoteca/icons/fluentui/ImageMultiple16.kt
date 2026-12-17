package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ImageMultiple16: ImageVector
    get() {
        if (_ImageMultiple16 != null) {
            return _ImageMultiple16!!
        }
        _ImageMultiple16 = ImageVector.Builder(
            name = "ImageMultiple16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.5f, 2f)
                arcTo(2.5f, 2.5f, 0f, false, false, 2f, 4.5f)
                verticalLineToRelative(5f)
                curveToRelative(0f, 0.5f, 0.15f, 0.98f, 0.41f, 1.38f)
                lineTo(5.8f, 7.5f)
                arcToRelative(1.71f, 1.71f, 0f, false, true, 2.42f, 0f)
                lineToRelative(3.38f, 3.38f)
                curveToRelative(0.26f, -0.4f, 0.41f, -0.87f, 0.41f, -1.38f)
                verticalLineToRelative(-5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 9.5f, 2f)
                horizontalLineToRelative(-5f)
                close()
                moveTo(10f, 5f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                arcToRelative(1f, 1f, 0f, false, true, 2f, 0f)
                close()
                moveToRelative(0.88f, 6.59f)
                lineTo(7.5f, 8.2f)
                arcToRelative(0.71f, 0.71f, 0f, false, false, -1f, 0f)
                lineToRelative(-3.38f, 3.38f)
                curveToRelative(0.4f, 0.26f, 0.87f, 0.41f, 1.38f, 0.41f)
                horizontalLineToRelative(5f)
                curveToRelative(0.5f, 0f, 0.98f, -0.15f, 1.38f, -0.41f)
                close()
                moveTo(5f, 13f)
                curveToRelative(0.46f, 0.6f, 1.18f, 1f, 2f, 1f)
                horizontalLineToRelative(2.5f)
                arcTo(4.5f, 4.5f, 0f, false, false, 14f, 9.5f)
                verticalLineTo(6f)
                curveToRelative(0f, -0.82f, -0.4f, -1.54f, -1f, -2f)
                verticalLineToRelative(5.5f)
                arcTo(3.5f, 3.5f, 0f, false, true, 9.5f, 13f)
                horizontalLineTo(5f)
                close()
            }
        }.build()
        return _ImageMultiple16!!
    }

@Suppress("ObjectPropertyName")
private var _ImageMultiple16: ImageVector? = null
