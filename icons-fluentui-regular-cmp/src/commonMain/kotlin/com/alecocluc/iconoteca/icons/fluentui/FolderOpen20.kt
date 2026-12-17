package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.FolderOpen20: ImageVector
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
                moveTo(3f, 5.5f)
                verticalLineToRelative(6.6f)
                lineToRelative(1.5f, -2.6f)
                arcTo(3f, 3f, 0f, false, true, 7.1f, 8f)
                horizontalLineTo(15f)
                verticalLineToRelative(-0.5f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.35f, -0.15f)
                lineToRelative(-1.71f, -1.7f)
                arcTo(0.5f, 0.5f, 0f, false, false, 7.09f, 4f)
                horizontalLineTo(4.5f)
                curveTo(3.67f, 4f, 3f, 4.67f, 3f, 5.5f)
                close()
                moveToRelative(1.28f, 10.48f)
                lineToRelative(0.22f, 0.02f)
                horizontalLineToRelative(9.4f)
                arcToRelative(2f, 2f, 0f, false, false, 1.73f, -1f)
                lineToRelative(2.17f, -3.75f)
                arcTo(1.5f, 1.5f, 0f, false, false, 16.5f, 9f)
                horizontalLineTo(7.1f)
                arcToRelative(2f, 2f, 0f, false, false, -1.73f, 1f)
                lineTo(3.2f, 13.75f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 1.08f, 2.23f)
                close()
                moveTo(2f, 14.46f)
                verticalLineTo(5.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4.5f, 3f)
                horizontalLineToRelative(2.59f)
                curveToRelative(0.4f, 0f, 0.78f, 0.16f, 1.06f, 0.44f)
                lineTo(9.7f, 5f)
                horizontalLineToRelative(3.79f)
                arcTo(2.5f, 2.5f, 0f, false, true, 16f, 7.5f)
                verticalLineTo(8f)
                horizontalLineToRelative(0.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 2.16f, 3.75f)
                lineTo(16.5f, 15.5f)
                arcToRelative(3f, 3f, 0f, false, true, -2.6f, 1.5f)
                horizontalLineTo(4.5f)
                arcToRelative(2.54f, 2.54f, 0f, false, true, -1.62f, -0.6f)
                arcTo(2.5f, 2.5f, 0f, false, true, 2f, 14.46f)
                close()
            }
        }.build()
        return _FolderOpen20!!
    }

@Suppress("ObjectPropertyName")
private var _FolderOpen20: ImageVector? = null
