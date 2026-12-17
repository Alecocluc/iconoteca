package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PanelTopGallery20: ImageVector
    get() {
        if (_PanelTopGallery20 != null) {
            return _PanelTopGallery20!!
        }
        _PanelTopGallery20 = ImageVector.Builder(
            name = "PanelTopGallery20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7f, 4f)
                horizontalLineTo(5f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, 3f)
                verticalLineToRelative(6f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, 3f)
                horizontalLineToRelative(10f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, -3f)
                verticalLineTo(7f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, -3f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(5f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(4f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(5f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(9f)
                horizontalLineToRelative(4f)
                verticalLineTo(4f)
                close()
                moveToRelative(1f, 5f)
                horizontalLineToRelative(4f)
                verticalLineTo(4f)
                horizontalLineTo(8f)
                verticalLineToRelative(5f)
                close()
            }
        }.build()
        return _PanelTopGallery20!!
    }

@Suppress("ObjectPropertyName")
private var _PanelTopGallery20: ImageVector? = null
