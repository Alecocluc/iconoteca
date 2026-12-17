package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.FolderDocument20: ImageVector
    get() {
        if (_FolderDocument20 != null) {
            return _FolderDocument20!!
        }
        _FolderDocument20 = ImageVector.Builder(
            name = "FolderDocument20",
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
                lineTo(9.5f, 4.8f)
                lineTo(7.44f, 6.85f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.35f, 0.15f)
                horizontalLineTo(2f)
                verticalLineTo(5.5f)
                close()
                moveTo(2f, 8f)
                verticalLineToRelative(6.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 4.5f, 17f)
                horizontalLineTo(11f)
                verticalLineToRelative(-6f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(2.59f)
                arcToRelative(2f, 2f, 0f, false, true, 1.41f, 0.59f)
                lineToRelative(1f, 1f)
                verticalLineTo(7.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 15.5f, 5f)
                horizontalLineToRelative(-4.8f)
                lineTo(8.16f, 7.56f)
                arcTo(1.5f, 1.5f, 0f, false, true, 7.09f, 8f)
                horizontalLineTo(2f)
                close()
                moveToRelative(11.25f, 2f)
                horizontalLineTo(15f)
                verticalLineToRelative(2.5f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineTo(19f)
                verticalLineToRelative(3.75f)
                curveToRelative(0f, 0.69f, -0.56f, 1.25f, -1.25f, 1.25f)
                horizontalLineToRelative(-4.5f)
                curveToRelative(-0.69f, 0f, -1.25f, -0.56f, -1.25f, -1.25f)
                verticalLineToRelative(-6.5f)
                curveToRelative(0f, -0.69f, 0.56f, -1.25f, 1.25f, -1.25f)
                close()
                moveTo(16f, 10f)
                lineToRelative(3f, 3f)
                horizontalLineToRelative(-2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineTo(10f)
                close()
            }
        }.build()
        return _FolderDocument20!!
    }

@Suppress("ObjectPropertyName")
private var _FolderDocument20: ImageVector? = null
