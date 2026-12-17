package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DocumentOnePageMultiple16: ImageVector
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
                moveTo(3f, 2.71f)
                curveTo(3f, 1.77f, 3.77f, 1f, 4.71f, 1f)
                horizontalLineToRelative(5.58f)
                curveToRelative(0.94f, 0f, 1.71f, 0.77f, 1.71f, 1.71f)
                verticalLineToRelative(8.58f)
                curveToRelative(0f, 0.94f, -0.77f, 1.71f, -1.71f, 1.71f)
                horizontalLineTo(4.7f)
                curveTo(3.77f, 13f, 3f, 12.23f, 3f, 11.29f)
                verticalLineTo(2.7f)
                close()
                moveToRelative(6.09f, 7.79f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.09f, -1f)
                horizontalLineTo(6f)
                lineToRelative(-0.09f, 0.02f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.09f, 0.99f)
                horizontalLineToRelative(3f)
                lineToRelative(0.09f, -0.01f)
                close()
                moveTo(9f, 7.5f)
                horizontalLineToRelative(0.09f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.09f, -1f)
                horizontalLineTo(5.91f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.09f, 1f)
                horizontalLineToRelative(3f)
                close()
                moveToRelative(0.09f, -3.02f)
                arcTo(0.5f, 0.5f, 0f, false, false, 9f, 3.5f)
                horizontalLineTo(6f)
                lineToRelative(-0.09f, 0.01f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.09f, 1f)
                horizontalLineToRelative(3f)
                lineToRelative(0.09f, -0.02f)
                close()
                moveTo(14f, 11.21f)
                verticalLineTo(4.75f)
                curveToRelative(0f, -0.7f, -0.4f, -1.3f, -1f, -1.58f)
                verticalLineTo(11f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, 3f)
                horizontalLineTo(5f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(4.21f)
                curveToRelative(2.1f, 0f, 3.79f, -1.7f, 3.79f, -3.79f)
                close()
            }
        }.build()
        return _DocumentOnePageMultiple16!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentOnePageMultiple16: ImageVector? = null
