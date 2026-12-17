package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Embark: ImageVector
    get() {
        if (_Embark != null) {
            return _Embark!!
        }
        _Embark = ImageVector.Builder(
            name = "Embark",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.658f, 16.662f)
                verticalLineToRelative(-6.644f)
                curveTo(9.197f, 10.017f, 13.687f, 5.533f, 13.69f, 0f)
                horizontalLineToRelative(6.653f)
                curveToRelative(-0.003f, 9.202f, -7.472f, 16.662f, -16.685f, 16.662f)
                close()
                moveTo(3.656f, 24f)
                verticalLineToRelative(-6.672f)
                horizontalLineToRelative(16.689f)
                verticalLineTo(24f)
                horizontalLineTo(3.657f)
            }
        }.build()
        return _Embark!!
    }

@Suppress("ObjectPropertyName")
private var _Embark: ImageVector? = null
