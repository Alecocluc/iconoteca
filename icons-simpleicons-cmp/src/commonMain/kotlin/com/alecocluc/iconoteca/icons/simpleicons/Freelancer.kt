package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Freelancer: ImageVector
    get() {
        if (_Freelancer != null) {
            return _Freelancer!!
        }
        _Freelancer = ImageVector.Builder(
            name = "Freelancer",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.096f, 3.076f)
                lineToRelative(1.634f, 2.292f)
                lineTo(24f, 3.076f)
                moveTo(5.503f, 20.924f)
                lineToRelative(4.474f, -4.374f)
                lineToRelative(-2.692f, -2.89f)
                moveToRelative(6.133f, -10.584f)
                lineTo(11.027f, 5.23f)
                lineToRelative(4.022f, 0.15f)
                moveTo(4.124f, 3.077f)
                lineToRelative(0.857f, 1.76f)
                lineToRelative(4.734f, 0.294f)
                moveToRelative(-3.058f, 7.072f)
                lineToRelative(3.497f, -6.522f)
                lineTo(0f, 5.13f)
                moveToRelative(7.064f, 7.485f)
                lineToRelative(3.303f, 3.548f)
                lineToRelative(3.643f, -3.57f)
                lineToRelative(1.13f, -6.652f)
                lineToRelative(-4.439f, -0.228f)
                close()
            }
        }.build()
        return _Freelancer!!
    }

@Suppress("ObjectPropertyName")
private var _Freelancer: ImageVector? = null
