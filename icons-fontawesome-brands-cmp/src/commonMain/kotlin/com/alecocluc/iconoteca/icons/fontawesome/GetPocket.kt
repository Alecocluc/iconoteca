package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.GetPocket: ImageVector
    get() {
        if (_GetPocket != null) {
            return _GetPocket!!
        }
        _GetPocket = ImageVector.Builder(
            name = "GetPocket",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(407.6f, 64f)
                lineToRelative(-367f, 0f)
                curveTo(18.5f, 64f, 0f, 82.5f, 0f, 104.6f)
                lineTo(0f, 239.8f)
                curveTo(0f, 364.5f, 99.7f, 464f, 224.2f, 464f)
                curveTo(348.2f, 464f, 448f, 364.5f, 448f, 239.8f)
                lineToRelative(0f, -135.2f)
                curveTo(448f, 82.2f, 430.3f, 64f, 407.6f, 64f)
                close()
                moveToRelative(-162f, 268.5f)
                curveToRelative(-12.4f, 11.8f, -31.4f, 11.1f, -42.4f, 0f)
                curveToRelative(-113.7f, -108.9f, -114.9f, -105.1f, -114.9f, -123.2f)
                curveToRelative(0f, -16.9f, 13.8f, -30.7f, 30.7f, -30.7f)
                curveToRelative(17f, 0f, 16.1f, 3.8f, 105.2f, 89.3f)
                curveToRelative(90.6f, -86.9f, 88.6f, -89.3f, 105.5f, -89.3f)
                reflectiveCurveToRelative(30.7f, 13.8f, 30.7f, 30.7f)
                curveToRelative(0f, 17.8f, -2.9f, 15.7f, -114.8f, 123.2f)
                close()
            }
        }.build()
        return _GetPocket!!
    }

@Suppress("ObjectPropertyName")
private var _GetPocket: ImageVector? = null
