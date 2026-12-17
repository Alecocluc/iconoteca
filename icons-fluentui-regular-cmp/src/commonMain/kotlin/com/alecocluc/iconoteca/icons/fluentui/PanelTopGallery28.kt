package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PanelTopGallery28: ImageVector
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
                moveTo(5.75f, 4f)
                arcTo(3.75f, 3.75f, 0f, false, false, 2f, 7.75f)
                verticalLineToRelative(12.5f)
                arcTo(3.75f, 3.75f, 0f, false, false, 5.75f, 24f)
                horizontalLineToRelative(16.5f)
                arcTo(3.75f, 3.75f, 0f, false, false, 26f, 20.25f)
                verticalLineTo(7.75f)
                arcTo(3.75f, 3.75f, 0f, false, false, 22.25f, 4f)
                horizontalLineTo(5.75f)
                close()
                moveTo(3.5f, 7.75f)
                curveToRelative(0f, -1.24f, 1.01f, -2.25f, 2.25f, -2.25f)
                horizontalLineTo(9.5f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(-6f)
                verticalLineTo(7.75f)
                close()
                moveToRelative(0f, 5.25f)
                horizontalLineToRelative(21f)
                verticalLineToRelative(7.25f)
                curveToRelative(0f, 1.24f, -1f, 2.25f, -2.25f, 2.25f)
                horizontalLineTo(5.75f)
                curveToRelative(-1.24f, 0f, -2.25f, -1f, -2.25f, -2.25f)
                verticalLineTo(13f)
                close()
                moveToRelative(21f, -1.5f)
                horizontalLineToRelative(-6f)
                verticalLineToRelative(-6f)
                horizontalLineToRelative(3.75f)
                curveToRelative(1.24f, 0f, 2.25f, 1f, 2.25f, 2.25f)
                verticalLineToRelative(3.75f)
                close()
                moveToRelative(-7.5f, -6f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(-6f)
                verticalLineToRelative(-6f)
                horizontalLineToRelative(6f)
                close()
            }
        }.build()
        return _PanelTopGallery28!!
    }

@Suppress("ObjectPropertyName")
private var _PanelTopGallery28: ImageVector? = null
