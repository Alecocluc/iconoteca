package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Adroll: ImageVector
    get() {
        if (_Adroll != null) {
            return _Adroll!!
        }
        _Adroll = ImageVector.Builder(
            name = "Adroll",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(24f, 12f)
                curveToRelative(0f, -6.01f, -4.727f, -10.886f, -10.886f, -10.886f)
                arcToRelative(10.863f, 10.863f, 0f, false, false, -9.508f, 5.578f)
                lineTo(8.914f, 12f)
                curveToRelative(0f, -2.323f, 1.958f, -4.2f, 4.2f, -4.2f)
                curveToRelative(2.377f, 0f, 4.2f, 1.877f, 4.2f, 4.2f)
                reflectiveCurveToRelative(-1.836f, 4.2f, -4.2f, 4.2f)
                horizontalLineTo(4.065f)
                arcTo(4.07f, 4.07f, 0f, false, false, 0f, 20.266f)
                verticalLineToRelative(2.62f)
                horizontalLineToRelative(13.114f)
                curveTo(19.232f, 22.886f, 24f, 18.01f, 24f, 12f)
            }
        }.build()
        return _Adroll!!
    }

@Suppress("ObjectPropertyName")
private var _Adroll: ImageVector? = null
