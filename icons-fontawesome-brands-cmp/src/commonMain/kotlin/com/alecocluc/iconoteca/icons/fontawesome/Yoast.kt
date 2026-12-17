package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.Yoast: ImageVector
    get() {
        if (_Yoast != null) {
            return _Yoast!!
        }
        _Yoast = ImageVector.Builder(
            name = "Yoast",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(91.3f, 76f)
                lineToRelative(186f, 0f)
                lineToRelative(-7f, 18.9f)
                lineToRelative(-179f, 0f)
                curveToRelative(-39.7f, 0f, -71.9f, 31.6f, -71.9f, 70.3f)
                lineToRelative(0f, 205.4f)
                curveToRelative(0f, 35.4f, 24.9f, 70.3f, 84f, 70.3f)
                lineToRelative(0f, 19.1f)
                lineToRelative(-12.1f, 0f)
                curveTo(41.2f, 460f, 0f, 419.8f, 0f, 370.5f)
                lineTo(0f, 165.2f)
                curveTo(0f, 115.9f, 40.7f, 76f, 91.3f, 76f)
                close()
                moveTo(320.4f, 20f)
                lineToRelative(66.5f, 0f)
                curveToRelative(-143.8f, 378.1f, -145.7f, 398.9f, -184.7f, 439.3f)
                curveToRelative(-20.8f, 21.6f, -49.3f, 31.7f, -78.3f, 32.7f)
                lineToRelative(0f, -51.1f)
                curveToRelative(49.2f, -7.7f, 64.6f, -49.9f, 64.6f, -75.3f)
                curveToRelative(0f, -20.1f, 0.6f, -12.6f, -82.1f, -223.2f)
                lineToRelative(61.4f, 0f)
                lineToRelative(50.4f, 156.6f)
                lineToRelative(102.2f, -279f)
                close()
                moveTo(448f, 161.5f)
                lineToRelative(0f, 298.5f)
                lineToRelative(-214f, 0f)
                curveToRelative(6.6f, -9.6f, 10.7f, -16.3f, 12.1f, -19.4f)
                lineToRelative(182.5f, 0f)
                lineToRelative(0f, -279.1f)
                curveToRelative(0f, -32.5f, -17.1f, -51.9f, -48.2f, -62.9f)
                lineTo(387.1f, 81f)
                curveToRelative(41.7f, 13.6f, 60.9f, 43.1f, 60.9f, 80.5f)
                close()
            }
        }.build()
        return _Yoast!!
    }

@Suppress("ObjectPropertyName")
private var _Yoast: ImageVector? = null
