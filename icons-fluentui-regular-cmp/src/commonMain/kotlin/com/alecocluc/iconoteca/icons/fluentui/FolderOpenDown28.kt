package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.FolderOpenDown28: ImageVector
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
                verticalLineTo(6.95f)
                arcTo(2.87f, 2.87f, 0f, false, true, 4.88f, 4f)
                horizontalLineToRelative(14.6f)
                curveToRelative(1.34f, 0f, 2.58f, 0.71f, 3.25f, 1.87f)
                lineToRelative(3.77f, 6.5f)
                arcTo(3.75f, 3.75f, 0f, false, true, 23.24f, 18f)
                horizontalLineTo(23f)
                verticalLineToRelative(0.25f)
                arcTo(3.75f, 3.75f, 0f, false, true, 19.25f, 22f)
                horizontalLineToRelative(-5.59f)
                arcToRelative(0.25f, 0.25f, 0f, false, false, -0.17f, 0.07f)
                lineToRelative(-2.12f, 2.12f)
                curveToRelative(-0.52f, 0.52f, -1.22f, 0.81f, -1.95f, 0.81f)
                horizontalLineTo(5.75f)
                close()
                moveToRelative(15.75f, -7f)
                horizontalLineTo(9.39f)
                arcTo(3.75f, 3.75f, 0f, false, true, 6f, 15.87f)
                lineToRelative(-2.5f, -5.23f)
                verticalLineToRelative(10.61f)
                curveToRelative(0f, 1.24f, 1f, 2.25f, 2.24f, 2.25f)
                horizontalLineToRelative(3.67f)
                curveToRelative(0.33f, 0f, 0.65f, -0.13f, 0.89f, -0.37f)
                lineToRelative(2.12f, -2.12f)
                curveToRelative(0.33f, -0.33f, 0.77f, -0.51f, 1.23f, -0.51f)
                horizontalLineToRelative(5.59f)
                curveToRelative(1.24f, 0f, 2.25f, -1f, 2.25f, -2.25f)
                verticalLineTo(18f)
                close()
                moveTo(19.47f, 5.5f)
                horizontalLineTo(4.87f)
                arcToRelative(1.36f, 1.36f, 0f, false, false, -1.23f, 1.95f)
                lineToRelative(3.72f, 7.77f)
                arcToRelative(2.25f, 2.25f, 0f, false, false, 2.03f, 1.28f)
                horizontalLineToRelative(13.85f)
                arcToRelative(2.25f, 2.25f, 0f, false, false, 1.95f, -3.38f)
                lineToRelative(-3.77f, -6.5f)
                arcToRelative(2.25f, 2.25f, 0f, false, false, -1.95f, -1.12f)
                close()
            }
        }.build()
        return _FolderOpenDown28!!
    }

@Suppress("ObjectPropertyName")
private var _FolderOpenDown28: ImageVector? = null
