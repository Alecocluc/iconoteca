package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.FolderOpen16: ImageVector
    get() {
        if (_FolderOpen16 != null) {
            return _FolderOpen16!!
        }
        _FolderOpen16 = ImageVector.Builder(
            name = "FolderOpen16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 4.5f)
                verticalLineToRelative(4.6f)
                lineToRelative(0.92f, -1.6f)
                arcTo(3f, 3f, 0f, false, true, 5.52f, 6f)
                horizontalLineToRelative(6.4f)
                curveToRelative(-0.21f, -0.58f, -0.77f, -1f, -1.42f, -1f)
                horizontalLineTo(7f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.35f, -0.15f)
                lineToRelative(-1.71f, -1.7f)
                arcTo(0.5f, 0.5f, 0f, false, false, 4.59f, 3f)
                horizontalLineTo(3.5f)
                curveTo(2.67f, 3f, 2f, 3.67f, 2f, 4.5f)
                close()
                moveTo(7.07f, 14f)
                arcTo(0.5f, 0.5f, 0f, false, true, 7f, 14f)
                horizontalLineTo(3.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 1f, 11.5f)
                verticalLineToRelative(-7f)
                arcTo(2.5f, 2.5f, 0f, false, true, 3.5f, 2f)
                horizontalLineToRelative(1.09f)
                curveToRelative(0.4f, 0f, 0.78f, 0.16f, 1.06f, 0.44f)
                lineTo(7.2f, 4f)
                horizontalLineToRelative(3.29f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 2.46f, 2.04f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 1.7f, 3.71f)
                lineToRelative(-1.58f, 2.75f)
                arcToRelative(3f, 3f, 0f, false, true, -2.6f, 1.5f)
                horizontalLineTo(7.07f)
                close()
                moveTo(5.52f, 7f)
                arcTo(2f, 2f, 0f, false, false, 3.8f, 8f)
                lineTo(2.2f, 10.75f)
                arcTo(1.5f, 1.5f, 0f, false, false, 3.5f, 13f)
                horizontalLineToRelative(6.98f)
                arcToRelative(2f, 2f, 0f, false, false, 1.73f, -1f)
                lineToRelative(1.59f, -2.75f)
                arcTo(1.5f, 1.5f, 0f, false, false, 12.5f, 7f)
                horizontalLineTo(5.52f)
                close()
            }
        }.build()
        return _FolderOpen16!!
    }

@Suppress("ObjectPropertyName")
private var _FolderOpen16: ImageVector? = null
