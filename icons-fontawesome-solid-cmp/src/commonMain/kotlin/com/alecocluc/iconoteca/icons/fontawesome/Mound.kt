package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Mound: ImageVector
    get() {
        if (_Mound != null) {
            return _Mound!!
        }
        _Mound = ImageVector.Builder(
            name = "Mound",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(112.4f, 179.2f)
                curveTo(142f, 127.7f, 196.8f, 96f, 256.2f, 96f)
                reflectiveCurveToRelative(114.2f, 31.7f, 143.9f, 83.2f)
                lineTo(508.7f, 368f)
                curveToRelative(12.3f, 21.3f, -3.1f, 48f, -27.7f, 48f)
                lineTo(31.5f, 416f)
                curveToRelative(-24.6f, 0f, -40f, -26.6f, -27.7f, -48f)
                lineTo(112.4f, 179.2f)
                close()
            }
        }.build()
        return _Mound!!
    }

@Suppress("ObjectPropertyName")
private var _Mound: ImageVector? = null
