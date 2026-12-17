package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TabDesktop28: ImageVector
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
                moveTo(13f, 3f)
                verticalLineToRelative(3.25f)
                arcTo(2.75f, 2.75f, 0f, false, false, 15.75f, 9f)
                horizontalLineTo(25f)
                verticalLineToRelative(12.25f)
                arcTo(3.75f, 3.75f, 0f, false, true, 21.25f, 25f)
                horizontalLineTo(6.75f)
                arcTo(3.75f, 3.75f, 0f, false, true, 3f, 21.25f)
                verticalLineTo(6.75f)
                arcTo(3.75f, 3.75f, 0f, false, true, 6.75f, 3f)
                horizontalLineTo(13f)
                close()
                moveToRelative(1.5f, 0f)
                verticalLineToRelative(3.25f)
                curveToRelative(0f, 0.69f, 0.56f, 1.25f, 1.25f, 1.25f)
                horizontalLineTo(25f)
                verticalLineToRelative(-0.75f)
                arcTo(3.75f, 3.75f, 0f, false, false, 21.25f, 3f)
                horizontalLineTo(14.5f)
                close()
            }
        }.build()
        return _TabDesktop28!!
    }

@Suppress("ObjectPropertyName")
private var _TabDesktop28: ImageVector? = null
