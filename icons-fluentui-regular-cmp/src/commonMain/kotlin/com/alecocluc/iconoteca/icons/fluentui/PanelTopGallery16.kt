package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PanelTopGallery16: ImageVector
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
                moveTo(4.5f, 3f)
                arcTo(2.5f, 2.5f, 0f, false, false, 2f, 5.5f)
                verticalLineToRelative(5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 4.5f, 13f)
                horizontalLineToRelative(7f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineToRelative(-5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 11.5f, 3f)
                horizontalLineToRelative(-7f)
                close()
                moveTo(3f, 5.5f)
                curveTo(3f, 4.67f, 3.67f, 4f, 4.5f, 4f)
                horizontalLineTo(6f)
                verticalLineToRelative(3f)
                horizontalLineTo(3f)
                verticalLineTo(5.5f)
                close()
                moveTo(3f, 8f)
                horizontalLineToRelative(10f)
                verticalLineToRelative(2.5f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-7f)
                arcTo(1.5f, 1.5f, 0f, false, true, 3f, 10.5f)
                verticalLineTo(8f)
                close()
                moveToRelative(10f, -1f)
                horizontalLineToRelative(-3f)
                verticalLineTo(4f)
                horizontalLineToRelative(1.5f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineTo(7f)
                close()
                moveTo(9f, 4f)
                verticalLineToRelative(3f)
                horizontalLineTo(7f)
                verticalLineTo(4f)
                horizontalLineToRelative(2f)
                close()
            }
        }.build()
        return _PanelTopGallery16!!
    }

@Suppress("ObjectPropertyName")
private var _PanelTopGallery16: ImageVector? = null
