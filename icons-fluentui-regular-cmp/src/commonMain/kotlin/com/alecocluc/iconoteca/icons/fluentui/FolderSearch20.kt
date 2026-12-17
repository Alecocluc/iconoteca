package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.FolderSearch20: ImageVector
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
                moveTo(2f, 5.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4.5f, 3f)
                horizontalLineToRelative(2.48f)
                curveToRelative(0.47f, 0f, 0.91f, 0.18f, 1.24f, 0.51f)
                lineTo(9.71f, 5f)
                horizontalLineToRelative(5.79f)
                arcTo(2.5f, 2.5f, 0f, false, true, 18f, 7.5f)
                verticalLineTo(12f)
                horizontalLineToRelative(-0.03f)
                arcTo(4.48f, 4.48f, 0f, false, false, 17f, 9.67f)
                verticalLineTo(7.5f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineTo(9.7f)
                lineTo(8.16f, 7.56f)
                arcTo(1.5f, 1.5f, 0f, false, true, 7.09f, 8f)
                horizontalLineTo(3f)
                verticalLineToRelative(6.5f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(6.17f)
                curveToRelative(0.65f, 0.53f, 1.45f, 0.88f, 2.33f, 0.97f)
                verticalLineTo(17f)
                horizontalLineTo(4.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 2f, 14.5f)
                verticalLineToRelative(-9f)
                close()
                moveTo(4.5f, 4f)
                curveTo(3.67f, 4f, 3f, 4.67f, 3f, 5.5f)
                verticalLineTo(7f)
                horizontalLineToRelative(4.09f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.35f, -0.15f)
                lineTo(8.79f, 5.5f)
                lineTo(7.51f, 4.22f)
                arcTo(0.75f, 0.75f, 0f, false, false, 6.98f, 4f)
                horizontalLineTo(4.5f)
                close()
                moveToRelative(9f, 12f)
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
