package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.FolderOpenVertical20: ImageVector
    get() {
        if (_FolderOpenVertical20 != null) {
            return _FolderOpenVertical20!!
        }
        _FolderOpenVertical20 = ImageVector.Builder(
            name = "FolderOpenVertical20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17f, 4.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 14.5f, 2f)
                horizontalLineTo(7.53f)
                lineToRelative(2.72f, 1.57f)
                arcTo(3.5f, 3.5f, 0f, false, true, 12f, 6.6f)
                verticalLineTo(16f)
                horizontalLineToRelative(0.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineTo(9.7f)
                lineToRelative(1.56f, -1.55f)
                curveToRelative(0.28f, -0.28f, 0.44f, -0.67f, 0.44f, -1.06f)
                verticalLineTo(4.5f)
                close()
                moveToRelative(-7.25f, -0.07f)
                arcTo(2.5f, 2.5f, 0f, false, true, 11f, 6.6f)
                verticalLineTo(17f)
                arcToRelative(2f, 2f, 0f, false, true, -3f, 1.73f)
                lineToRelative(-3.75f, -2.16f)
                arcTo(2.5f, 2.5f, 0f, false, true, 3f, 14.4f)
                verticalLineTo(4f)
                arcToRelative(2f, 2f, 0f, false, true, 3f, -1.73f)
                lineToRelative(3.75f, 2.16f)
                close()
            }
        }.build()
        return _FolderOpenVertical20!!
    }

@Suppress("ObjectPropertyName")
private var _FolderOpenVertical20: ImageVector? = null
