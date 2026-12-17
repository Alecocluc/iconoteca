package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.Chrome: ImageVector
    get() {
        if (_Chrome != null) {
            return _Chrome!!
        }
        _Chrome = ImageVector.Builder(
            name = "Chrome",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 256f)
                curveToRelative(0f, -46.6f, 12.5f, -90.4f, 34.3f, -128.9f)
                lineTo(144.1f, 318.3f)
                curveToRelative(21.9f, 39.2f, 63.8f, 65.7f, 111.9f, 65.7f)
                curveToRelative(14.3f, 0f, 27.1f, -2.3f, 40.8f, -6.6f)
                lineTo(220.5f, 509.6f)
                curveTo(95.9f, 492.3f, 0f, 385.3f, 0f, 256f)
                close()
                moveToRelative(365.1f, 65.6f)
                curveToRelative(12.3f, -19.2f, 18.9f, -42.5f, 18.9f, -65.6f)
                curveToRelative(0f, -38.2f, -16.8f, -72.5f, -43.3f, -96f)
                lineToRelative(152.7f, 0f)
                curveToRelative(12f, 29.6f, 18.6f, 62.1f, 18.6f, 96f)
                curveToRelative(0f, 141.4f, -114.6f, 255.1f, -256f, 256f)
                lineTo(365.1f, 321.6f)
                close()
                moveTo(477.8f, 128f)
                lineTo(256f, 128f)
                curveToRelative(-62.9f, 0f, -113.7f, 44.1f, -125.5f, 102.7f)
                lineTo(54.2f, 98.5f)
                curveTo(101f, 38.5f, 174f, 0f, 256f, 0f)
                curveTo(350.8f, 0f, 433.5f, 51.5f, 477.8f, 128f)
                close()
                moveTo(344f, 256f)
                arcToRelative(88f, 88f, 0f, true, true, -176f, 0f)
                arcToRelative(88f, 88f, 0f, true, true, 176f, 0f)
                close()
            }
        }.build()
        return _Chrome!!
    }

@Suppress("ObjectPropertyName")
private var _Chrome: ImageVector? = null
