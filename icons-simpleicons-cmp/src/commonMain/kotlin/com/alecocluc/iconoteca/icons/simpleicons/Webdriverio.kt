package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Webdriverio: ImageVector
    get() {
        if (_Webdriverio != null) {
            return _Webdriverio!!
        }
        _Webdriverio = ImageVector.Builder(
            name = "Webdriverio",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(1.875f, 0f)
                curveTo(0.836f, 0f, 0f, 0.836f, 0f, 1.875f)
                verticalLineToRelative(20.25f)
                curveTo(0f, 23.164f, 0.836f, 24f, 1.875f, 24f)
                horizontalLineToRelative(20.25f)
                curveTo(23.164f, 24f, 24f, 23.164f, 24f, 22.125f)
                verticalLineTo(1.875f)
                curveTo(24f, 0.836f, 23.164f, 0f, 22.125f, 0f)
                close()
                moveTo(2.25f, 6f)
                horizontalLineTo(3f)
                verticalLineTo(18f)
                horizontalLineTo(2.25f)
                close()
                moveTo(9.335f, 6f)
                horizontalLineTo(10.125f)
                lineTo(5.29f, 18f)
                horizontalLineTo(4.499f)
                close()
                moveTo(16.125f, 6f)
                curveToRelative(3.314f, 0f, 6f, 2.686f, 6f, 6f)
                curveToRelative(0f, 3.314f, -2.686f, 6f, -6f, 6f)
                curveToRelative(-3.314f, 0f, -6f, -2.686f, -6f, -6f)
                curveToRelative(0f, -3.314f, 2.686f, -6f, 6f, -6f)
                close()
                moveToRelative(0f, 0.75f)
                curveToRelative(-2.899f, 0f, -5.25f, 2.351f, -5.25f, 5.25f)
                curveToRelative(0f, 2.899f, 2.351f, 5.25f, 5.25f, 5.25f)
                curveToRelative(2.899f, 0f, 5.25f, -2.351f, 5.25f, -5.25f)
                curveToRelative(0f, -2.899f, -2.351f, -5.25f, -5.25f, -5.25f)
                close()
            }
        }.build()
        return _Webdriverio!!
    }

@Suppress("ObjectPropertyName")
private var _Webdriverio: ImageVector? = null
