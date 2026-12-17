package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.Servicestack: ImageVector
    get() {
        if (_Servicestack != null) {
            return _Servicestack!!
        }
        _Servicestack = ImageVector.Builder(
            name = "Servicestack",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(96f, 216f)
                curveToRelative(81.7f, 10.2f, 273.7f, 102.3f, 304f, 232f)
                lineTo(8f, 448f)
                curveToRelative(99.5f, -8.1f, 184.5f, -137f, 88f, -232f)
                close()
                moveTo(128f, 64f)
                curveToRelative(32.3f, 35.6f, 47.7f, 83.9f, 46.4f, 133.6f)
                curveToRelative(82.9f, 33.7f, 207.3f, 123.7f, 233.6f, 250.4f)
                lineToRelative(96f, 0f)
                curveTo(463.3f, 231.9f, 230.8f, 79.5f, 128f, 64f)
                close()
            }
        }.build()
        return _Servicestack!!
    }

@Suppress("ObjectPropertyName")
private var _Servicestack: ImageVector? = null
