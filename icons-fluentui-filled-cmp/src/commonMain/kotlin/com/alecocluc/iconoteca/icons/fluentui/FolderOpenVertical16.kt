package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.FolderOpenVertical16: ImageVector
    get() {
        if (_FolderOpenVertical16 != null) {
            return _FolderOpenVertical16!!
        }
        _FolderOpenVertical16 = ImageVector.Builder(
            name = "FolderOpenVertical16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.5f, 1f)
                horizontalLineTo(6.53f)
                lineToRelative(1.72f, 1f)
                arcTo(3.5f, 3.5f, 0f, false, true, 10f, 5.01f)
                verticalLineToRelative(7.93f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2f, -2.45f)
                verticalLineTo(7.2f)
                lineToRelative(1.56f, -1.55f)
                curveToRelative(0.28f, -0.28f, 0.44f, -0.67f, 0.44f, -1.06f)
                verticalLineTo(3.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 11.5f, 1f)
                close()
                moveTo(9f, 5.02f)
                verticalLineTo(13f)
                arcToRelative(2f, 2f, 0f, false, true, -3f, 1.73f)
                lineToRelative(-2.75f, -1.59f)
                arcTo(2.5f, 2.5f, 0f, false, true, 2f, 10.98f)
                verticalLineTo(3f)
                arcToRelative(2f, 2f, 0f, false, true, 3f, -1.73f)
                lineToRelative(2.75f, 1.59f)
                arcTo(2.5f, 2.5f, 0f, false, true, 9f, 5.02f)
                close()
            }
        }.build()
        return _FolderOpenVertical16!!
    }

@Suppress("ObjectPropertyName")
private var _FolderOpenVertical16: ImageVector? = null
