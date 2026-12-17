package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.FolderMultiple20: ImageVector
    get() {
        if (_FolderMultiple20 != null) {
            return _FolderMultiple20!!
        }
        _FolderMultiple20 = ImageVector.Builder(
            name = "FolderMultiple20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17f, 7.76f)
                curveToRelative(0.6f, 0.55f, 1f, 1.35f, 1f, 2.24f)
                verticalLineToRelative(2f)
                arcToRelative(5f, 5f, 0f, false, true, -5f, 5f)
                horizontalLineTo(7f)
                arcToRelative(3f, 3f, 0f, false, true, -2.24f, -1f)
                horizontalLineTo(13f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, -4f)
                verticalLineTo(7.76f)
                close()
                moveTo(6.87f, 3f)
                arcToRelative(2f, 2f, 0f, false, true, 1.41f, 0.59f)
                lineTo(9.71f, 5f)
                horizontalLineTo(13f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, 3f)
                verticalLineToRelative(4f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, 3f)
                horizontalLineTo(5f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, -3f)
                verticalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, -3f)
                horizontalLineToRelative(1.88f)
                close()
                moveToRelative(1.41f, 4.41f)
                arcTo(2f, 2f, 0f, false, true, 6.88f, 8f)
                horizontalLineTo(3f)
                verticalLineToRelative(4f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(8f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineTo(8f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(9.7f)
                lineTo(8.3f, 7.41f)
                close()
                moveTo(5f, 4f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(3.88f)
                arcToRelative(1f, 1f, 0f, false, false, 0.7f, -0.3f)
                lineTo(8.8f, 5.5f)
                lineTo(7.6f, 4.3f)
                arcToRelative(1f, 1f, 0f, false, false, -0.71f, -0.3f)
                horizontalLineTo(5f)
                close()
            }
        }.build()
        return _FolderMultiple20!!
    }

@Suppress("ObjectPropertyName")
private var _FolderMultiple20: ImageVector? = null
