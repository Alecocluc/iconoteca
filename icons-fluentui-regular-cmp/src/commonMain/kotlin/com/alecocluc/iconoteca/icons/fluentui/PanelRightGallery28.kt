package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PanelRightGallery28: ImageVector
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
                moveTo(22.25f, 4f)
                arcTo(3.75f, 3.75f, 0f, false, true, 26f, 7.75f)
                verticalLineToRelative(11.5f)
                arcTo(3.75f, 3.75f, 0f, false, true, 22.25f, 23f)
                horizontalLineTo(5.75f)
                arcTo(3.75f, 3.75f, 0f, false, true, 2f, 19.25f)
                verticalLineTo(7.75f)
                arcTo(3.75f, 3.75f, 0f, false, true, 5.75f, 4f)
                horizontalLineToRelative(16.5f)
                close()
                moveToRelative(2.25f, 3.75f)
                curveToRelative(0f, -1.24f, -1.01f, -2.25f, -2.25f, -2.25f)
                horizontalLineTo(18.5f)
                verticalLineTo(10f)
                horizontalLineToRelative(6f)
                verticalLineTo(7.75f)
                close()
                moveToRelative(-6f, 7.75f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(-4f)
                horizontalLineToRelative(-6f)
                verticalLineToRelative(4f)
                close()
                moveToRelative(0f, 1.5f)
                verticalLineToRelative(4.5f)
                horizontalLineToRelative(3.75f)
                curveToRelative(1.24f, 0f, 2.25f, -1f, 2.25f, -2.25f)
                verticalLineTo(17f)
                horizontalLineToRelative(-6f)
                close()
                moveTo(17f, 21.5f)
                verticalLineToRelative(-16f)
                horizontalLineTo(5.75f)
                curveToRelative(-1.24f, 0f, -2.25f, 1f, -2.25f, 2.25f)
                verticalLineToRelative(11.5f)
                curveToRelative(0f, 1.24f, 1f, 2.25f, 2.25f, 2.25f)
                horizontalLineTo(17f)
                close()
            }
        }.build()
        return _PanelRightGallery28!!
    }

@Suppress("ObjectPropertyName")
private var _PanelRightGallery28: ImageVector? = null
