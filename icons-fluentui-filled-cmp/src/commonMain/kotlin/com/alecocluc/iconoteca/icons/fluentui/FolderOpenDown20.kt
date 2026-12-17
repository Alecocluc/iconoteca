package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.FolderOpenDown20: ImageVector
    get() {
        if (_FolderOpenDown20 != null) {
            return _FolderOpenDown20!!
        }
        _FolderOpenDown20 = ImageVector.Builder(
            name = "FolderOpenDown20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.5f, 17f)
                arcTo(2.5f, 2.5f, 0f, false, true, 2f, 14.5f)
                verticalLineTo(7.53f)
                lineToRelative(1.57f, 2.72f)
                arcTo(3.5f, 3.5f, 0f, false, false, 6.6f, 12f)
                horizontalLineTo(16f)
                verticalLineToRelative(0.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineTo(9.7f)
                lineToRelative(-1.55f, 1.56f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.06f, 0.44f)
                horizontalLineTo(4.5f)
                close()
                moveToRelative(-0.07f, -7.25f)
                arcTo(2.5f, 2.5f, 0f, false, false, 6.6f, 11f)
                horizontalLineTo(17f)
                arcToRelative(2f, 2f, 0f, false, false, 1.73f, -3f)
                lineToRelative(-2.16f, -3.75f)
                arcTo(2.5f, 2.5f, 0f, false, false, 14.4f, 3f)
                horizontalLineTo(4f)
                arcToRelative(2f, 2f, 0f, false, false, -1.73f, 3f)
                lineToRelative(2.16f, 3.75f)
                close()
            }
        }.build()
        return _FolderOpenDown20!!
    }

@Suppress("ObjectPropertyName")
private var _FolderOpenDown20: ImageVector? = null
