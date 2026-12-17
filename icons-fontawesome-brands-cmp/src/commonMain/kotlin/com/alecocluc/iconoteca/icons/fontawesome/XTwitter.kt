package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.XTwitter: ImageVector
    get() {
        if (_XTwitter != null) {
            return _XTwitter!!
        }
        _XTwitter = ImageVector.Builder(
            name = "XTwitter",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(357.2f, 48f)
                lineTo(427.8f, 48f)
                lineTo(273.6f, 224.2f)
                lineTo(455f, 464f)
                lineTo(313f, 464f)
                lineTo(201.7f, 318.6f)
                lineTo(74.5f, 464f)
                lineTo(3.8f, 464f)
                lineTo(168.7f, 275.5f)
                lineTo(-5.2f, 48f)
                lineTo(140.4f, 48f)
                lineTo(240.9f, 180.9f)
                lineTo(357.2f, 48f)
                close()
                moveTo(332.4f, 421.8f)
                lineToRelative(39.1f, 0f)
                lineToRelative(-252.4f, -333.8f)
                lineToRelative(-42f, 0f)
                lineToRelative(255.3f, 333.8f)
                close()
            }
        }.build()
        return _XTwitter!!
    }

@Suppress("ObjectPropertyName")
private var _XTwitter: ImageVector? = null
