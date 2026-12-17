package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ImageMultiple32: ImageVector
    get() {
        if (_ImageMultiple32 != null) {
            return _ImageMultiple32!!
        }
        _ImageMultiple32 = ImageVector.Builder(
            name = "ImageMultiple32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 7f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineToRelative(14f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                verticalLineToRelative(14f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(7f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(7f)
                close()
                moveToRelative(4f, -2f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(14f)
                curveToRelative(0f, 0.2f, 0.03f, 0.38f, 0.08f, 0.55f)
                lineToRelative(7.32f, -6.91f)
                curveToRelative(0.9f, -0.85f, 2.3f, -0.85f, 3.2f, 0f)
                lineToRelative(7.32f, 6.91f)
                arcTo(2f, 2f, 0f, false, false, 23f, 21f)
                verticalLineTo(7f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(7f)
                close()
                moveToRelative(0f, 18f)
                horizontalLineToRelative(14f)
                arcToRelative(2f, 2f, 0f, false, false, 0.48f, -0.06f)
                lineToRelative(-7.25f, -6.85f)
                arcToRelative(0.33f, 0.33f, 0f, false, false, -0.46f, 0f)
                lineToRelative(-7.25f, 6.85f)
                arcTo(2f, 2f, 0f, false, false, 7f, 23f)
                close()
                moveToRelative(11.5f, -11f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 0f, -3f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, 3f)
                close()
                moveToRelative(-8f, 16.5f)
                arcToRelative(4f, 4f, 0f, false, true, -3.46f, -2f)
                horizontalLineTo(21f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, 5.5f, -5.5f)
                verticalLineTo(7.04f)
                arcToRelative(4f, 4f, 0f, false, true, 2f, 3.46f)
                verticalLineTo(21f)
                arcToRelative(7.5f, 7.5f, 0f, false, true, -7.5f, 7.5f)
                horizontalLineTo(10.5f)
                close()
            }
        }.build()
        return _ImageMultiple32!!
    }

@Suppress("ObjectPropertyName")
private var _ImageMultiple32: ImageVector? = null
