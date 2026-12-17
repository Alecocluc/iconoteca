package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.FolderMultiple20: ImageVector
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
                moveTo(13f, 5f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, 3f)
                verticalLineToRelative(4f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, 3f)
                horizontalLineTo(5f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, -3f)
                verticalLineTo(8f)
                horizontalLineToRelative(4.88f)
                arcToRelative(2f, 2f, 0f, false, false, 1.41f, -0.59f)
                lineTo(10.71f, 5f)
                horizontalLineTo(13f)
                close()
                moveTo(6.88f, 3f)
                arcToRelative(2f, 2f, 0f, false, true, 1.41f, 0.59f)
                lineToRelative(1.21f, 1.2f)
                lineToRelative(-1.91f, 1.92f)
                arcToRelative(1f, 1f, 0f, false, true, -0.71f, 0.29f)
                horizontalLineTo(2f)
                verticalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, -3f)
                horizontalLineToRelative(1.88f)
                close()
            }
        }.build()
        return _FolderMultiple20!!
    }

@Suppress("ObjectPropertyName")
private var _FolderMultiple20: ImageVector? = null
