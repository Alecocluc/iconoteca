package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.Stubber: ImageVector
    get() {
        if (_Stubber != null) {
            return _Stubber!!
        }
        _Stubber = ImageVector.Builder(
            name = "Stubber",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(136.5f, 294.2f)
                lineToRelative(58.8f, 22.9f)
                curveToRelative(9.1f, -36.8f, 25.4f, -61.1f, 55f, -61.1f)
                curveToRelative(49.4f, 0f, 71.4f, 63.6f, 142.4f, 63.6f)
                curveToRelative(15.6f, 0f, 35.9f, -2.8f, 55.3f, -13.3f)
                lineToRelative(0f, 61.7f)
                curveToRelative(0f, 61.8f, -50.4f, 112f, -112.3f, 112f)
                lineTo(0f, 480f)
                lineTo(41.8f, 424f)
                lineTo(0f, 368f)
                lineTo(41.7f, 312f)
                lineTo(0f, 256.1f)
                lineTo(41.8f, 200.1f)
                lineTo(0f, 144.1f)
                lineTo(41.8f, 88f)
                lineTo(0f, 32f)
                lineTo(335.7f, 32f)
                curveTo(397.6f, 32f, 448f, 82.3f, 448f, 144.1f)
                lineToRelative(0f, 51.3f)
                curveToRelative(-9.2f, 36.3f, -25.9f, 60.6f, -55f, 60.6f)
                curveToRelative(-49.6f, 0f, -71.6f, -63.5f, -142.4f, -63.5f)
                curveToRelative(-35.9f, 0f, -95.2f, 14.6f, -114.1f, 101.6f)
                lineToRelative(0f, 0.1f)
                close()
            }
        }.build()
        return _Stubber!!
    }

@Suppress("ObjectPropertyName")
private var _Stubber: ImageVector? = null
