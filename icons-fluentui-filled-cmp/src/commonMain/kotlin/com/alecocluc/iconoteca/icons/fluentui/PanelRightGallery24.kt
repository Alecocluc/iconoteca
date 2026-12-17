package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PanelRightGallery24: ImageVector
    get() {
        if (_PanelRightGallery24 != null) {
            return _PanelRightGallery24!!
        }
        _PanelRightGallery24 = ImageVector.Builder(
            name = "PanelRightGallery24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18.75f, 4f)
                curveTo(20.55f, 4f, 22f, 5.46f, 22f, 7.25f)
                verticalLineTo(8.5f)
                horizontalLineToRelative(-6f)
                verticalLineToRelative(-3f)
                horizontalLineTo(5.25f)
                curveToRelative(-0.97f, 0f, -1.75f, 0.78f, -1.75f, 1.75f)
                verticalLineToRelative(9.5f)
                curveToRelative(0f, 0.97f, 0.78f, 1.75f, 1.75f, 1.75f)
                horizontalLineTo(16f)
                verticalLineToRelative(-3f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(1.25f)
                curveToRelative(0f, 1.8f, -1.46f, 3.25f, -3.25f, 3.25f)
                horizontalLineTo(5.25f)
                arcTo(3.25f, 3.25f, 0f, false, true, 2f, 16.75f)
                verticalLineToRelative(-9.5f)
                curveTo(2f, 5.45f, 3.46f, 4f, 5.25f, 4f)
                horizontalLineToRelative(13.5f)
                close()
                moveTo(22f, 14f)
                verticalLineToRelative(-4f)
                horizontalLineToRelative(-6f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(6f)
                close()
            }
        }.build()
        return _PanelRightGallery24!!
    }

@Suppress("ObjectPropertyName")
private var _PanelRightGallery24: ImageVector? = null
