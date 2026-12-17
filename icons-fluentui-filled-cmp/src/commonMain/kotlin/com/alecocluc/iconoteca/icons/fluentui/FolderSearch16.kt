package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.FolderSearch16: ImageVector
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
                verticalLineTo(6f)
                horizontalLineToRelative(4.59f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.35f, -0.15f)
                lineTo(8f, 3.8f)
                lineTo(6.65f, 2.44f)
                arcTo(1.5f, 1.5f, 0f, false, false, 5.59f, 2f)
                horizontalLineTo(3.5f)
                close()
                moveTo(1f, 11.5f)
                verticalLineTo(7f)
                horizontalLineToRelative(4.59f)
                curveToRelative(0.4f, 0f, 0.78f, -0.16f, 1.06f, -0.44f)
                lineTo(9.2f, 4f)
                horizontalLineToRelative(3.29f)
                arcTo(2.5f, 2.5f, 0f, false, true, 15f, 6.5f)
                verticalLineTo(10f)
                horizontalLineToRelative(-0.03f)
                arcToRelative(4.5f, 4.5f, 0f, true, false, -7.3f, 4f)
                horizontalLineTo(3.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 1f, 11.5f)
                close()
                moveToRelative(9.5f, 2.5f)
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
