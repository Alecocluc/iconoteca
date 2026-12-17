package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.FolderOpen16: ImageVector
    get() {
        if (_FolderOpen16 != null) {
            return _FolderOpen16!!
        }
        _FolderOpen16 = ImageVector.Builder(
            name = "FolderOpen16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(1f, 4.5f)
                verticalLineToRelative(4.97f)
                lineToRelative(1f, -1.72f)
                arcTo(3.5f, 3.5f, 0f, false, true, 5.01f, 6f)
                horizontalLineToRelative(7.93f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -2.45f, -2f)
                horizontalLineTo(7.2f)
                lineTo(5.66f, 2.44f)
                arcTo(1.5f, 1.5f, 0f, false, false, 4.59f, 2f)
                horizontalLineTo(3.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 1f, 4.5f)
                close()
                moveTo(5.02f, 7f)
                horizontalLineTo(13f)
                arcToRelative(2f, 2f, 0f, false, true, 1.73f, 3f)
                lineToRelative(-1.59f, 2.75f)
                arcTo(2.5f, 2.5f, 0f, false, true, 10.98f, 14f)
                horizontalLineTo(3f)
                arcToRelative(2f, 2f, 0f, false, true, -1.73f, -3f)
                lineToRelative(1.59f, -2.75f)
                arcTo(2.5f, 2.5f, 0f, false, true, 5.02f, 7f)
                close()
            }
        }.build()
        return _FolderOpen16!!
    }

@Suppress("ObjectPropertyName")
private var _FolderOpen16: ImageVector? = null
