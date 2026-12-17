package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.FolderSearch16: ImageVector
    get() {
        if (_FolderSearch16 != null) {
            return _FolderSearch16!!
        }
        _FolderSearch16 = ImageVector.Builder(
            name = "FolderSearch16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.5f, 2f)
                arcTo(2.5f, 2.5f, 0f, false, false, 1f, 4.5f)
                verticalLineToRelative(7f)
                arcTo(2.5f, 2.5f, 0f, false, false, 3.5f, 14f)
                horizontalLineToRelative(4.17f)
                arcToRelative(4.53f, 4.53f, 0f, false, true, -0.91f, -1f)
                horizontalLineTo(3.5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 2f, 11.5f)
                verticalLineTo(7f)
                horizontalLineToRelative(3.59f)
                curveToRelative(0.4f, 0f, 0.78f, -0.16f, 1.06f, -0.44f)
                lineTo(8.2f, 5f)
                horizontalLineToRelative(4.29f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(1.17f)
                curveToRelative(0.53f, 0.65f, 0.88f, 1.45f, 0.97f, 2.33f)
                horizontalLineTo(15f)
                verticalLineTo(6.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 12.5f, 4f)
                horizontalLineTo(8.2f)
                lineTo(6.66f, 2.44f)
                arcTo(1.5f, 1.5f, 0f, false, false, 5.59f, 2f)
                horizontalLineTo(3.5f)
                close()
                moveTo(2f, 6f)
                verticalLineTo(4.5f)
                curveTo(2f, 3.67f, 2.67f, 3f, 3.5f, 3f)
                horizontalLineToRelative(2.09f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.35f, 0.15f)
                lineTo(7.29f, 4.5f)
                lineTo(5.94f, 5.85f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.35f, 0.15f)
                horizontalLineTo(2f)
                close()
                moveToRelative(8.5f, 8f)
                curveToRelative(0.79f, 0f, 1.51f, -0.26f, 2.1f, -0.7f)
                lineToRelative(2.55f, 2.55f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.7f, -0.7f)
                lineTo(13.3f, 12.6f)
                arcToRelative(3.5f, 3.5f, 0f, true, false, -2.8f, 1.4f)
                close()
                moveToRelative(0f, -1f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, 0f, -5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 0f, 5f)
                close()
            }
        }.build()
        return _FolderSearch16!!
    }

@Suppress("ObjectPropertyName")
private var _FolderSearch16: ImageVector? = null
