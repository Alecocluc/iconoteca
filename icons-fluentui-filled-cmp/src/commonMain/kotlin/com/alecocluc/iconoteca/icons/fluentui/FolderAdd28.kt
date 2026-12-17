package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.FolderAdd28: ImageVector
    get() {
        if (_FolderAdd28 != null) {
            return _FolderAdd28!!
        }
        _FolderAdd28 = ImageVector.Builder(
            name = "FolderAdd28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 6.75f)
                arcTo(3.75f, 3.75f, 0f, false, true, 5.75f, 3f)
                horizontalLineToRelative(3.67f)
                curveToRelative(0.73f, 0f, 1.43f, 0.29f, 1.95f, 0.8f)
                lineToRelative(1.88f, 1.89f)
                lineToRelative(-2.94f, 2.94f)
                curveToRelative(-0.24f, 0.24f, -0.56f, 0.37f, -0.89f, 0.37f)
                horizontalLineTo(2f)
                verticalLineTo(6.75f)
                close()
                moveToRelative(0f, 3.75f)
                verticalLineToRelative(9.75f)
                arcTo(3.75f, 3.75f, 0f, false, false, 5.75f, 24f)
                horizontalLineToRelative(8.75f)
                arcTo(7.5f, 7.5f, 0f, false, true, 26f, 14.4f)
                verticalLineTo(9.75f)
                arcTo(3.75f, 3.75f, 0f, false, false, 22.25f, 6f)
                horizontalLineToRelative(-7.19f)
                lineToRelative(-3.7f, 3.7f)
                curveToRelative(-0.51f, 0.51f, -1.2f, 0.8f, -1.94f, 0.8f)
                horizontalLineTo(2f)
                close()
                moveToRelative(25f, 9f)
                arcToRelative(6.5f, 6.5f, 0f, true, true, -13f, 0f)
                arcToRelative(6.5f, 6.5f, 0f, false, true, 13f, 0f)
                close()
                moveToRelative(-6f, -4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineTo(19f)
                horizontalLineToRelative(-3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineTo(20f)
                verticalLineToRelative(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(20f)
                horizontalLineToRelative(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(21f)
                verticalLineToRelative(-3.5f)
                close()
            }
        }.build()
        return _FolderAdd28!!
    }

@Suppress("ObjectPropertyName")
private var _FolderAdd28: ImageVector? = null
