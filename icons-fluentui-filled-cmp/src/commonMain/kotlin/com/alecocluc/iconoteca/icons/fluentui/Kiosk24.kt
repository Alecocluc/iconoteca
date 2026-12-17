package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Kiosk24: ImageVector
    get() {
        if (_Kiosk24 != null) {
            return _Kiosk24!!
        }
        _Kiosk24 = ImageVector.Builder(
            name = "Kiosk24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.25f, 2f)
                curveTo(5.01f, 2f, 4f, 3f, 4f, 4.25f)
                verticalLineToRelative(6.5f)
                curveTo(4f, 11.99f, 5f, 13f, 6.25f, 13f)
                horizontalLineTo(9.5f)
                verticalLineToRelative(7.5f)
                horizontalLineTo(7.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(8.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineTo(14.5f)
                verticalLineTo(13f)
                horizontalLineToRelative(3.25f)
                curveToRelative(1.24f, 0f, 2.25f, -1f, 2.25f, -2.25f)
                verticalLineToRelative(-6.5f)
                curveTo(20f, 3.01f, 19f, 2f, 17.75f, 2f)
                horizontalLineTo(6.25f)
                close()
                moveTo(11f, 20.5f)
                verticalLineTo(13f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(7.5f)
                horizontalLineToRelative(-2f)
                close()
            }
        }.build()
        return _Kiosk24!!
    }

@Suppress("ObjectPropertyName")
private var _Kiosk24: ImageVector? = null
