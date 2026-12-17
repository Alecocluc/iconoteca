package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.FolderOpen28: ImageVector
    get() {
        if (_FolderOpen28 != null) {
            return _FolderOpen28!!
        }
        _FolderOpen28 = ImageVector.Builder(
            name = "FolderOpen28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.75f, 3f)
                arcTo(3.75f, 3.75f, 0f, false, false, 2f, 6.75f)
                verticalLineToRelative(14.3f)
                arcTo(2.86f, 2.86f, 0f, false, false, 4.88f, 24f)
                horizontalLineToRelative(14.6f)
                curveToRelative(1.34f, 0f, 2.58f, -0.71f, 3.25f, -1.87f)
                lineToRelative(3.77f, -6.5f)
                arcTo(3.75f, 3.75f, 0f, false, false, 23.24f, 10f)
                horizontalLineTo(23f)
                verticalLineToRelative(-0.25f)
                arcTo(3.75f, 3.75f, 0f, false, false, 19.25f, 6f)
                horizontalLineToRelative(-5.59f)
                arcToRelative(0.25f, 0.25f, 0f, false, true, -0.17f, -0.07f)
                lineTo(11.37f, 3.8f)
                arcTo(2.75f, 2.75f, 0f, false, false, 9.42f, 3f)
                horizontalLineTo(5.75f)
                close()
                moveToRelative(15.75f, 7f)
                horizontalLineTo(9.39f)
                curveToRelative(-1.44f, 0f, -2.76f, 0.83f, -3.38f, 2.13f)
                lineToRelative(-2.5f, 5.23f)
                verticalLineTo(6.75f)
                curveToRelative(0f, -1.24f, 1f, -2.25f, 2.24f, -2.25f)
                horizontalLineToRelative(3.67f)
                curveToRelative(0.33f, 0f, 0.65f, 0.13f, 0.89f, 0.37f)
                lineToRelative(2.12f, 2.12f)
                curveToRelative(0.33f, 0.33f, 0.77f, 0.51f, 1.23f, 0.51f)
                horizontalLineToRelative(5.59f)
                curveToRelative(1.24f, 0f, 2.25f, 1f, 2.25f, 2.25f)
                verticalLineTo(10f)
                close()
                moveToRelative(-2.03f, 12.5f)
                horizontalLineTo(4.87f)
                arcToRelative(1.36f, 1.36f, 0f, false, true, -1.23f, -1.95f)
                lineToRelative(3.72f, -7.77f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, 2.03f, -1.28f)
                horizontalLineToRelative(13.85f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, 1.95f, 3.38f)
                lineToRelative(-3.77f, 6.5f)
                curveToRelative(-0.4f, 0.7f, -1.15f, 1.12f, -1.95f, 1.12f)
                close()
            }
        }.build()
        return _FolderOpen28!!
    }

@Suppress("ObjectPropertyName")
private var _FolderOpen28: ImageVector? = null
