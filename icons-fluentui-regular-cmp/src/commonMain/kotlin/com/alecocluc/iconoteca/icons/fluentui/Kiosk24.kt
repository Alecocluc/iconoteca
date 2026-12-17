package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Kiosk24: ImageVector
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
                moveTo(4f, 4.25f)
                curveTo(4f, 3.01f, 5f, 2f, 6.25f, 2f)
                horizontalLineToRelative(11.5f)
                curveTo(18.99f, 2f, 20f, 3f, 20f, 4.25f)
                verticalLineToRelative(6.5f)
                curveToRelative(0f, 1.24f, -1f, 2.25f, -2.25f, 2.25f)
                horizontalLineTo(14.5f)
                verticalLineToRelative(7.5f)
                horizontalLineToRelative(1.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-8.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineTo(9.5f)
                verticalLineTo(13f)
                horizontalLineTo(6.25f)
                curveTo(5.01f, 13f, 4f, 12f, 4f, 10.75f)
                verticalLineToRelative(-6.5f)
                close()
                moveTo(11f, 13f)
                verticalLineToRelative(7.5f)
                horizontalLineToRelative(2f)
                verticalLineTo(13f)
                horizontalLineToRelative(-2f)
                close()
                moveTo(6.25f, 3.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(6.5f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineToRelative(11.5f)
                curveToRelative(0.41f, 0f, 0.75f, -0.34f, 0.75f, -0.75f)
                verticalLineToRelative(-6.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                horizontalLineTo(6.25f)
                close()
            }
        }.build()
        return _Kiosk24!!
    }

@Suppress("ObjectPropertyName")
private var _Kiosk24: ImageVector? = null
