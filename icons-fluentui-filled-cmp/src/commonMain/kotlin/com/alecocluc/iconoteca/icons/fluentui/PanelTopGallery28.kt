package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PanelTopGallery28: ImageVector
    get() {
        if (_PanelTopGallery28 != null) {
            return _PanelTopGallery28!!
        }
        _PanelTopGallery28 = ImageVector.Builder(
            name = "PanelTopGallery28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9f, 4f)
                horizontalLineTo(5.75f)
                curveToRelative(-0.88f, 0f, -1.7f, 0.3f, -2.34f, 0.82f)
                curveToRelative(-0.24f, 0.16f, -0.44f, 0.36f, -0.59f, 0.6f)
                arcTo(3.73f, 3.73f, 0f, false, false, 2f, 7.74f)
                verticalLineToRelative(12.5f)
                arcTo(3.75f, 3.75f, 0f, false, false, 5.75f, 24f)
                horizontalLineToRelative(16.5f)
                arcTo(3.75f, 3.75f, 0f, false, false, 26f, 20.25f)
                verticalLineTo(7.75f)
                arcTo(3.73f, 3.73f, 0f, false, false, 22.25f, 4f)
                horizontalLineTo(19f)
                verticalLineToRelative(8f)
                horizontalLineToRelative(5.5f)
                verticalLineToRelative(8.25f)
                curveToRelative(0f, 1.24f, -1f, 2.25f, -2.25f, 2.25f)
                horizontalLineTo(5.75f)
                curveToRelative(-1.24f, 0f, -2.25f, -1f, -2.25f, -2.25f)
                verticalLineTo(12f)
                horizontalLineTo(9f)
                verticalLineTo(4f)
                close()
                moveToRelative(1.5f, 8f)
                horizontalLineToRelative(7f)
                verticalLineTo(4f)
                horizontalLineToRelative(-7f)
                verticalLineToRelative(8f)
                close()
            }
        }.build()
        return _PanelTopGallery28!!
    }

@Suppress("ObjectPropertyName")
private var _PanelTopGallery28: ImageVector? = null
