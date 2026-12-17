package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ImageMultiple16: ImageVector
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
                moveTo(10f, 5f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                arcToRelative(1f, 1f, 0f, false, true, 2f, 0f)
                close()
                moveTo(4.5f, 2f)
                arcTo(2.5f, 2.5f, 0f, false, false, 2f, 4.5f)
                verticalLineToRelative(5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 4.5f, 12f)
                horizontalLineToRelative(5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 12f, 9.5f)
                verticalLineToRelative(-5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 9.5f, 2f)
                horizontalLineToRelative(-5f)
                close()
                moveTo(3f, 4.5f)
                curveTo(3f, 3.67f, 3.67f, 3f, 4.5f, 3f)
                horizontalLineToRelative(5f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(5f)
                curveToRelative(0f, 0.23f, -0.05f, 0.45f, -0.15f, 0.65f)
                lineTo(8.21f, 7.5f)
                arcToRelative(1.71f, 1.71f, 0f, false, false, -2.42f, 0f)
                lineToRelative(-2.64f, 2.65f)
                arcTo(1.5f, 1.5f, 0f, false, true, 3f, 9.5f)
                verticalLineToRelative(-5f)
                close()
                moveToRelative(0.85f, 6.35f)
                lineTo(6.5f, 8.21f)
                arcToRelative(0.71f, 0.71f, 0f, false, true, 1f, 0f)
                lineToRelative(2.65f, 2.64f)
                curveToRelative(-0.2f, 0.1f, -0.42f, 0.15f, -0.65f, 0.15f)
                horizontalLineToRelative(-5f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -0.65f, -0.15f)
                close()
                moveTo(7f, 14f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2f, -1f)
                horizontalLineToRelative(4.5f)
                arcTo(3.5f, 3.5f, 0f, false, false, 13f, 9.5f)
                verticalLineTo(4f)
                curveToRelative(0.6f, 0.46f, 1f, 1.18f, 1f, 2f)
                verticalLineToRelative(3.5f)
                arcTo(4.5f, 4.5f, 0f, false, true, 9.5f, 14f)
                horizontalLineTo(7f)
                close()
            }
        }.build()
        return _ImageMultiple16!!
    }

@Suppress("ObjectPropertyName")
private var _ImageMultiple16: ImageVector? = null
