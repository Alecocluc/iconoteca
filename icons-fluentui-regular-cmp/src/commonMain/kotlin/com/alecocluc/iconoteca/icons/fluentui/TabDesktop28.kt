package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TabDesktop28: ImageVector
    get() {
        if (_TabDesktop28 != null) {
            return _TabDesktop28!!
        }
        _TabDesktop28 = ImageVector.Builder(
            name = "TabDesktop28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.75f, 3f)
                arcTo(3.75f, 3.75f, 0f, false, false, 3f, 6.75f)
                verticalLineToRelative(14.5f)
                arcTo(3.75f, 3.75f, 0f, false, false, 6.75f, 25f)
                horizontalLineToRelative(14.5f)
                arcTo(3.75f, 3.75f, 0f, false, false, 25f, 21.25f)
                verticalLineTo(6.75f)
                arcTo(3.75f, 3.75f, 0f, false, false, 21.25f, 3f)
                horizontalLineTo(6.75f)
                close()
                moveTo(4.5f, 6.75f)
                curveToRelative(0f, -1.24f, 1f, -2.25f, 2.25f, -2.25f)
                horizontalLineTo(13f)
                verticalLineToRelative(1.75f)
                arcTo(2.75f, 2.75f, 0f, false, false, 15.75f, 9f)
                horizontalLineToRelative(7.75f)
                verticalLineToRelative(12.25f)
                curveToRelative(0f, 1.24f, -1f, 2.25f, -2.25f, 2.25f)
                horizontalLineTo(6.75f)
                curveToRelative(-1.24f, 0f, -2.25f, -1f, -2.25f, -2.25f)
                verticalLineTo(6.75f)
                close()
                moveToRelative(19f, 0.75f)
                horizontalLineToRelative(-7.75f)
                curveToRelative(-0.69f, 0f, -1.25f, -0.56f, -1.25f, -1.25f)
                verticalLineTo(4.5f)
                horizontalLineToRelative(6.75f)
                curveToRelative(1.24f, 0f, 2.25f, 1f, 2.25f, 2.25f)
                verticalLineToRelative(0.75f)
                close()
            }
        }.build()
        return _TabDesktop28!!
    }

@Suppress("ObjectPropertyName")
private var _TabDesktop28: ImageVector? = null
