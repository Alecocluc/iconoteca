package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.FolderSwap16: ImageVector
    get() {
        if (_FolderSwap16 != null) {
            return _FolderSwap16!!
        }
        _FolderSwap16 = ImageVector.Builder(
            name = "FolderSwap16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(1f, 4.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 3.5f, 2f)
                horizontalLineToRelative(2.09f)
                curveToRelative(0.4f, 0f, 0.78f, 0.16f, 1.06f, 0.44f)
                lineTo(8f, 3.79f)
                lineTo(5.94f, 5.85f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.35f, 0.15f)
                horizontalLineTo(1f)
                verticalLineTo(4.5f)
                close()
                moveTo(1f, 7f)
                verticalLineToRelative(4.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 3.5f, 14f)
                horizontalLineToRelative(2.38f)
                lineToRelative(-0.44f, -0.44f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, -2.12f)
                lineToRelative(2f, -2f)
                arcTo(1.5f, 1.5f, 0f, false, true, 9.9f, 11f)
                horizontalLineToRelative(1.18f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 2.47f, -1.56f)
                lineTo(15f, 10.88f)
                verticalLineTo(6.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 12.5f, 4f)
                horizontalLineTo(9.2f)
                lineTo(6.66f, 6.56f)
                arcTo(1.5f, 1.5f, 0f, false, true, 5.59f, 7f)
                horizontalLineTo(1f)
                close()
                moveToRelative(7.85f, 3.85f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, -0.7f)
                lineToRelative(-2f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 0.7f)
                lineToRelative(2f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineTo(7.71f, 13f)
                horizontalLineToRelative(5.58f)
                lineToRelative(-1.14f, 1.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, 0.7f)
                lineToRelative(2f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.7f)
                lineToRelative(-2f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineTo(13.29f, 12f)
                horizontalLineTo(7.71f)
                lineToRelative(1.14f, -1.15f)
                close()
            }
        }.build()
        return _FolderSwap16!!
    }

@Suppress("ObjectPropertyName")
private var _FolderSwap16: ImageVector? = null
