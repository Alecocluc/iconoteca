package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.FolderOpenDown28: ImageVector
    get() {
        if (_FolderOpenDown28 != null) {
            return _FolderOpenDown28!!
        }
        _FolderOpenDown28 = ImageVector.Builder(
            name = "FolderOpenDown28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.75f, 25f)
                arcTo(3.75f, 3.75f, 0f, false, true, 2f, 21.25f)
                verticalLineTo(9.48f)
                lineToRelative(2.65f, 5.53f)
                arcTo(5.25f, 5.25f, 0f, false, false, 9.4f, 18f)
                horizontalLineTo(23f)
                verticalLineToRelative(0.25f)
                arcTo(3.75f, 3.75f, 0f, false, true, 19.25f, 22f)
                horizontalLineToRelative(-5.59f)
                arcToRelative(0.25f, 0.25f, 0f, false, false, -0.17f, 0.07f)
                lineToRelative(-2.12f, 2.12f)
                curveToRelative(-0.52f, 0.52f, -1.22f, 0.8f, -1.95f, 0.8f)
                horizontalLineTo(5.75f)
                close()
                moveTo(2.12f, 6.23f)
                lineToRelative(-0.01f, -0.02f)
                arcTo(1.64f, 1.64f, 0f, false, true, 3.64f, 4f)
                horizontalLineToRelative(15.97f)
                curveToRelative(1.34f, 0f, 2.58f, 0.71f, 3.25f, 1.87f)
                lineToRelative(3.77f, 6.5f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, -2.38f, 4.13f)
                horizontalLineTo(9.39f)
                arcTo(3.75f, 3.75f, 0f, false, true, 6f, 14.37f)
                lineTo(2.16f, 6.34f)
                arcToRelative(1.64f, 1.64f, 0f, false, true, -0.04f, -0.1f)
                close()
            }
        }.build()
        return _FolderOpenDown28!!
    }

@Suppress("ObjectPropertyName")
private var _FolderOpenDown28: ImageVector? = null
