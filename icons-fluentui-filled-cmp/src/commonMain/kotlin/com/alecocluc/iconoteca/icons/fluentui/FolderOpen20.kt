package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.FolderOpen20: ImageVector
    get() {
        if (_FolderOpen20 != null) {
            return _FolderOpen20!!
        }
        _FolderOpen20 = ImageVector.Builder(
            name = "FolderOpen20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.5f, 3f)
                arcTo(2.5f, 2.5f, 0f, false, false, 2f, 5.5f)
                verticalLineToRelative(6.97f)
                lineToRelative(1.57f, -2.72f)
                arcTo(3.5f, 3.5f, 0f, false, true, 6.6f, 8f)
                horizontalLineTo(16f)
                verticalLineToRelative(-0.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 13.5f, 5f)
                horizontalLineTo(9.7f)
                lineTo(8.16f, 3.44f)
                arcTo(1.5f, 1.5f, 0f, false, false, 7.09f, 3f)
                horizontalLineTo(4.5f)
                close()
                moveToRelative(-0.07f, 7.25f)
                arcTo(2.5f, 2.5f, 0f, false, true, 6.6f, 9f)
                horizontalLineTo(17f)
                arcToRelative(2f, 2f, 0f, false, true, 1.73f, 3f)
                lineToRelative(-2.16f, 3.75f)
                arcTo(2.5f, 2.5f, 0f, false, true, 14.4f, 17f)
                horizontalLineTo(4f)
                arcToRelative(2f, 2f, 0f, false, true, -1.73f, -3f)
                lineToRelative(2.16f, -3.75f)
                close()
            }
        }.build()
        return _FolderOpen20!!
    }

@Suppress("ObjectPropertyName")
private var _FolderOpen20: ImageVector? = null
