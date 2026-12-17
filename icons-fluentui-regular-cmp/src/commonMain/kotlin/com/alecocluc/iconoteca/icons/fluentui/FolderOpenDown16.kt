package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.FolderOpenDown16: ImageVector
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
                moveTo(2f, 11.5f)
                verticalLineTo(6.9f)
                lineToRelative(0.92f, 1.6f)
                arcToRelative(3f, 3f, 0f, false, false, 2.6f, 1.5f)
                horizontalLineToRelative(6.4f)
                curveToRelative(-0.21f, 0.58f, -0.77f, 1f, -1.42f, 1f)
                horizontalLineTo(7f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.35f, 0.15f)
                lineToRelative(-1.71f, 1.7f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.35f, 0.15f)
                horizontalLineTo(3.5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 2f, 11.5f)
                close()
                moveTo(7.07f, 2f)
                arcTo(0.5f, 0.5f, 0f, false, false, 7f, 2f)
                horizontalLineTo(3.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 1f, 4.5f)
                verticalLineToRelative(7f)
                arcTo(2.5f, 2.5f, 0f, false, false, 3.5f, 14f)
                horizontalLineToRelative(1.09f)
                curveToRelative(0.4f, 0f, 0.78f, -0.16f, 1.06f, -0.44f)
                lineTo(7.2f, 12f)
                horizontalLineToRelative(3.29f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.46f, -2.04f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 1.7f, -3.71f)
                lineTo(13.08f, 3.5f)
                arcToRelative(3f, 3f, 0f, false, false, -2.6f, -1.5f)
                horizontalLineTo(7.07f)
                close()
                moveTo(5.52f, 9f)
                arcTo(2f, 2f, 0f, false, true, 3.8f, 8f)
                lineTo(2.2f, 5.25f)
                arcTo(1.5f, 1.5f, 0f, false, true, 3.5f, 3f)
                horizontalLineToRelative(6.98f)
                arcToRelative(2f, 2f, 0f, false, true, 1.73f, 1f)
                lineToRelative(1.59f, 2.75f)
                arcTo(1.5f, 1.5f, 0f, false, true, 12.5f, 9f)
                horizontalLineTo(5.52f)
                close()
            }
        }.build()
        return _FolderOpenDown16!!
    }

@Suppress("ObjectPropertyName")
private var _FolderOpenDown16: ImageVector? = null
