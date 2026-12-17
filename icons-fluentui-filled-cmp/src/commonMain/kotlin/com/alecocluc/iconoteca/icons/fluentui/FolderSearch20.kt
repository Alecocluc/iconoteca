package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.FolderSearch20: ImageVector
    get() {
        if (_FolderSearch20 != null) {
            return _FolderSearch20!!
        }
        _FolderSearch20 = ImageVector.Builder(
            name = "FolderSearch20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.5f, 3f)
                arcTo(2.5f, 2.5f, 0f, false, false, 2f, 5.5f)
                verticalLineTo(7f)
                horizontalLineToRelative(5.09f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.35f, -0.15f)
                lineTo(9.5f, 4.8f)
                lineTo(8.22f, 3.51f)
                arcTo(1.75f, 1.75f, 0f, false, false, 6.98f, 3f)
                horizontalLineTo(4.5f)
                close()
                moveTo(2f, 14.5f)
                verticalLineTo(8f)
                horizontalLineToRelative(5.09f)
                curveToRelative(0.4f, 0f, 0.78f, -0.16f, 1.06f, -0.44f)
                lineTo(10.7f, 5f)
                horizontalLineToRelative(4.79f)
                arcTo(2.5f, 2.5f, 0f, false, true, 18f, 7.5f)
                verticalLineTo(12f)
                horizontalLineToRelative(-0.03f)
                arcTo(4.5f, 4.5f, 0f, true, false, 13f, 16.97f)
                verticalLineTo(17f)
                horizontalLineTo(4.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 2f, 14.5f)
                close()
                moveTo(13.5f, 16f)
                curveToRelative(0.79f, 0f, 1.51f, -0.26f, 2.1f, -0.7f)
                lineToRelative(2.55f, 2.55f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.7f, -0.7f)
                lineTo(16.3f, 14.6f)
                arcToRelative(3.5f, 3.5f, 0f, true, false, -2.8f, 1.4f)
                close()
                moveToRelative(0f, -1f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, 0f, -5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 0f, 5f)
                close()
            }
        }.build()
        return _FolderSearch20!!
    }

@Suppress("ObjectPropertyName")
private var _FolderSearch20: ImageVector? = null
