package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DocumentOnePageMultiple16: ImageVector
    get() {
        if (_DocumentOnePageMultiple16 != null) {
            return _DocumentOnePageMultiple16!!
        }
        _DocumentOnePageMultiple16 = ImageVector.Builder(
            name = "DocumentOnePageMultiple16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.5f, 10f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.41f, 0.5f)
                horizontalLineTo(6f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.09f, -0.98f)
                lineTo(6f, 9.5f)
                horizontalLineToRelative(3f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                close()
                moveToRelative(-0.41f, -2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.09f, -1f)
                horizontalLineTo(5.91f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.09f, 1f)
                horizontalLineToRelative(3.09f)
                close()
                moveTo(9.5f, 4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.41f, 0.48f)
                lineTo(9f, 4.5f)
                horizontalLineTo(6f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.09f, -0.99f)
                horizontalLineTo(9f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                close()
                moveTo(3f, 2.7f)
                curveTo(3f, 1.77f, 3.77f, 1f, 4.71f, 1f)
                horizontalLineToRelative(5.58f)
                curveToRelative(0.94f, 0f, 1.71f, 0.77f, 1.71f, 1.71f)
                verticalLineToRelative(8.58f)
                curveToRelative(0f, 0.94f, -0.77f, 1.71f, -1.71f, 1.71f)
                horizontalLineTo(4.7f)
                curveTo(3.77f, 13f, 3f, 12.23f, 3f, 11.29f)
                verticalLineTo(2.7f)
                close()
                moveTo(10.29f, 2f)
                horizontalLineTo(4.7f)
                curveToRelative(-0.39f, 0f, -0.71f, 0.32f, -0.71f, 0.71f)
                verticalLineToRelative(8.58f)
                curveToRelative(0f, 0.4f, 0.32f, 0.71f, 0.71f, 0.71f)
                horizontalLineToRelative(5.58f)
                curveToRelative(0.39f, 0f, 0.71f, -0.32f, 0.71f, -0.71f)
                verticalLineTo(2.7f)
                curveToRelative(0f, -0.4f, -0.32f, -0.71f, -0.71f, -0.71f)
                close()
                moveTo(13f, 11f)
                verticalLineTo(3.17f)
                curveToRelative(0.6f, 0.28f, 1f, 0.88f, 1f, 1.58f)
                verticalLineToRelative(6.46f)
                curveToRelative(0f, 2.1f, -1.7f, 3.79f, -3.79f, 3.79f)
                horizontalLineTo(6f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                horizontalLineToRelative(5f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, -3f)
                close()
            }
        }.build()
        return _DocumentOnePageMultiple16!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentOnePageMultiple16: ImageVector? = null
