package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Octagon: ImageVector
    get() {
        if (_Octagon != null) {
            return _Octagon!!
        }
        _Octagon = ImageVector.Builder(
            name = "Octagon",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(188.6f, 0.1f)
                curveToRelative(-17f, 0f, -33.3f, 6.7f, -45.3f, 18.7f)
                lineTo(19.2f, 143f)
                curveTo(7.2f, 155f, 0.5f, 171.2f, 0.5f, 188.2f)
                lineToRelative(0f, 135.6f)
                curveToRelative(0f, 17f, 6.7f, 33.3f, 18.7f, 45.3f)
                lineTo(143.4f, 493.2f)
                curveToRelative(12f, 12f, 28.3f, 18.7f, 45.3f, 18.7f)
                lineToRelative(135.6f, 0f)
                curveToRelative(17f, 0f, 33.3f, -6.7f, 45.3f, -18.7f)
                lineTo(493.6f, 369f)
                curveToRelative(12f, -12f, 18.7f, -28.3f, 18.7f, -45.3f)
                lineToRelative(0f, -135.6f)
                curveToRelative(0f, -17f, -6.7f, -33.3f, -18.7f, -45.3f)
                lineTo(369.5f, 18.8f)
                curveToRelative(-12f, -12f, -28.3f, -18.7f, -45.3f, -18.7f)
                lineTo(188.6f, 0.1f)
                close()
            }
        }.build()
        return _Octagon!!
    }

@Suppress("ObjectPropertyName")
private var _Octagon: ImageVector? = null
