package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PanelRightGallery28: ImageVector
    get() {
        if (_PanelRightGallery28 != null) {
            return _PanelRightGallery28!!
        }
        _PanelRightGallery28 = ImageVector.Builder(
            name = "PanelRightGallery28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(26f, 7.75f)
                arcTo(3.75f, 3.75f, 0f, false, false, 22.25f, 4f)
                horizontalLineTo(5.75f)
                arcTo(3.75f, 3.75f, 0f, false, false, 2f, 7.75f)
                verticalLineToRelative(11.5f)
                arcTo(3.75f, 3.75f, 0f, false, false, 5.75f, 23f)
                horizontalLineToRelative(16.5f)
                arcTo(3.75f, 3.75f, 0f, false, false, 26f, 19.25f)
                verticalLineTo(17.5f)
                horizontalLineToRelative(-8f)
                verticalLineToRelative(4f)
                horizontalLineTo(5.75f)
                curveToRelative(-1.24f, 0f, -2.25f, -1f, -2.25f, -2.25f)
                verticalLineTo(7.75f)
                curveToRelative(0f, -1.24f, 1f, -2.25f, 2.25f, -2.25f)
                horizontalLineTo(18f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(8f)
                verticalLineTo(7.75f)
                close()
                moveTo(18f, 16f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(-5f)
                horizontalLineToRelative(-8f)
                verticalLineToRelative(5f)
                close()
            }
        }.build()
        return _PanelRightGallery28!!
    }

@Suppress("ObjectPropertyName")
private var _PanelRightGallery28: ImageVector? = null
