package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.FolderOpenDown20: ImageVector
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
                moveTo(3f, 14.5f)
                verticalLineTo(7.9f)
                lineToRelative(1.5f, 2.6f)
                arcTo(3f, 3f, 0f, false, false, 7.1f, 12f)
                horizontalLineTo(15f)
                verticalLineToRelative(0.5f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.35f, 0.15f)
                lineToRelative(-1.71f, 1.7f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.35f, 0.15f)
                horizontalLineTo(4.5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 3f, 14.5f)
                close()
                moveTo(4.28f, 4.02f)
                lineTo(4.5f, 4f)
                horizontalLineToRelative(9.4f)
                arcToRelative(2f, 2f, 0f, false, true, 1.73f, 1f)
                lineToRelative(2.17f, 3.75f)
                arcTo(1.5f, 1.5f, 0f, false, true, 16.5f, 11f)
                horizontalLineTo(7.1f)
                arcToRelative(2f, 2f, 0f, false, true, -1.73f, -1f)
                lineTo(3.2f, 6.25f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 1.08f, -2.23f)
                close()
                moveTo(2f, 5.54f)
                verticalLineToRelative(8.96f)
                arcTo(2.5f, 2.5f, 0f, false, false, 4.5f, 17f)
                horizontalLineToRelative(2.59f)
                curveToRelative(0.4f, 0f, 0.78f, -0.16f, 1.06f, -0.44f)
                lineTo(9.7f, 15f)
                horizontalLineToRelative(3.79f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineTo(12f)
                horizontalLineToRelative(0.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.16f, -3.75f)
                lineTo(16.5f, 4.5f)
                arcTo(3f, 3f, 0f, false, false, 13.9f, 3f)
                horizontalLineTo(4.5f)
                arcToRelative(2.54f, 2.54f, 0f, false, false, -1.62f, 0.6f)
                arcTo(2.5f, 2.5f, 0f, false, false, 2f, 5.54f)
                close()
            }
        }.build()
        return _FolderOpenDown20!!
    }

@Suppress("ObjectPropertyName")
private var _FolderOpenDown20: ImageVector? = null
