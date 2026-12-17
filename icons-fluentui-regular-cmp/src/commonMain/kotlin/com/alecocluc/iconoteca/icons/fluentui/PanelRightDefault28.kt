package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PanelRightDefault28: ImageVector
    get() {
        if (_PanelRightDefault28 != null) {
            return _PanelRightDefault28!!
        }
        _PanelRightDefault28 = ImageVector.Builder(
            name = "PanelRightDefault28",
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
                verticalLineToRelative(12.5f)
                arcTo(3.75f, 3.75f, 0f, false, true, 22.25f, 24f)
                horizontalLineTo(5.75f)
                arcTo(3.75f, 3.75f, 0f, false, true, 2f, 20.25f)
                verticalLineTo(7.75f)
                arcTo(3.75f, 3.75f, 0f, false, true, 5.75f, 4f)
                horizontalLineToRelative(16.5f)
                close()
                moveTo(5.75f, 5.5f)
                curveToRelative(-1.24f, 0f, -2.25f, 1f, -2.25f, 2.25f)
                verticalLineToRelative(12.5f)
                curveToRelative(0f, 1.24f, 1.01f, 2.25f, 2.25f, 2.25f)
                horizontalLineTo(17f)
                verticalLineToRelative(-17f)
                horizontalLineTo(5.75f)
                close()
                moveToRelative(12.75f, 17f)
                horizontalLineToRelative(3.75f)
                curveToRelative(1.24f, 0f, 2.25f, -1f, 2.25f, -2.25f)
                verticalLineTo(7.75f)
                curveToRelative(0f, -1.24f, -1f, -2.25f, -2.25f, -2.25f)
                horizontalLineTo(18.5f)
                verticalLineToRelative(17f)
                close()
            }
        }.build()
        return _PanelRightDefault28!!
    }

@Suppress("ObjectPropertyName")
private var _PanelRightDefault28: ImageVector? = null
