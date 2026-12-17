package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.FolderOpenDown16: ImageVector
    get() {
        if (_FolderOpenDown16 != null) {
            return _FolderOpenDown16!!
        }
        _FolderOpenDown16 = ImageVector.Builder(
            name = "FolderOpenDown16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(1f, 11.5f)
                verticalLineTo(6.53f)
                lineToRelative(1f, 1.72f)
                arcTo(3.5f, 3.5f, 0f, false, false, 5.01f, 10f)
                horizontalLineToRelative(7.93f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.45f, 2f)
                horizontalLineTo(7.2f)
                lineToRelative(-1.55f, 1.56f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.06f, 0.44f)
                horizontalLineTo(3.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 1f, 11.5f)
                close()
                moveTo(5.02f, 9f)
                horizontalLineTo(13f)
                arcToRelative(2f, 2f, 0f, false, false, 1.73f, -3f)
                lineToRelative(-1.59f, -2.75f)
                arcTo(2.5f, 2.5f, 0f, false, false, 10.98f, 2f)
                horizontalLineTo(3f)
                arcToRelative(2f, 2f, 0f, false, false, -1.73f, 3f)
                lineToRelative(1.59f, 2.75f)
                arcTo(2.5f, 2.5f, 0f, false, false, 5.02f, 9f)
                close()
            }
        }.build()
        return _FolderOpenDown16!!
    }

@Suppress("ObjectPropertyName")
private var _FolderOpenDown16: ImageVector? = null
