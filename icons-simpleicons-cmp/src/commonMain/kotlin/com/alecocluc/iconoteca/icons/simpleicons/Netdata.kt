package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Netdata: ImageVector
    get() {
        if (_Netdata != null) {
            return _Netdata!!
        }
        _Netdata = ImageVector.Builder(
            name = "Netdata",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.764f, 21.827f)
                horizontalLineTo(9.922f)
                lineTo(0f, 2.173f)
                horizontalLineToRelative(14.084f)
                curveToRelative(5.476f, 0.01f, 9.913f, 4.565f, 9.916f, 10.183f)
                curveToRelative(-0.009f, 5.235f, -4.14f, 9.47f, -9.238f, 9.47f)
                close()
            }
        }.build()
        return _Netdata!!
    }

@Suppress("ObjectPropertyName")
private var _Netdata: ImageVector? = null
