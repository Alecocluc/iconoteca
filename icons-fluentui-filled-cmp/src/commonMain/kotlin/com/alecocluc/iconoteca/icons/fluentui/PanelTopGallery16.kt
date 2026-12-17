package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PanelTopGallery16: ImageVector
    get() {
        if (_PanelTopGallery16 != null) {
            return _PanelTopGallery16!!
        }
        _PanelTopGallery16 = ImageVector.Builder(
            name = "PanelTopGallery16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5f, 3f)
                horizontalLineToRelative(-0.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 2f, 5.5f)
                verticalLineToRelative(5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 4.5f, 13f)
                horizontalLineToRelative(7f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineToRelative(-5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 11.5f, 3f)
                horizontalLineTo(11f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(3.5f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-7f)
                arcTo(1.5f, 1.5f, 0f, false, true, 3f, 10.5f)
                verticalLineTo(7f)
                horizontalLineToRelative(2f)
                verticalLineTo(3f)
                close()
                moveToRelative(1f, 4f)
                horizontalLineToRelative(4f)
                verticalLineTo(3f)
                horizontalLineTo(6f)
                verticalLineToRelative(4f)
                close()
            }
        }.build()
        return _PanelTopGallery16!!
    }

@Suppress("ObjectPropertyName")
private var _PanelTopGallery16: ImageVector? = null
