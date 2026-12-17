package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.Css3Alt: ImageVector
    get() {
        if (_Css3Alt != null) {
            return _Css3Alt!!
        }
        _Css3Alt = ImageVector.Builder(
            name = "Css3Alt",
            defaultWidth = 384.dp,
            defaultHeight = 512.dp,
            viewportWidth = 384f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 32f)
                lineTo(34.9f, 427.8f)
                lineTo(192f, 480f)
                lineTo(349.1f, 427.8f)
                lineTo(384f, 32f)
                lineTo(0f, 32f)
                close()
                moveToRelative(313.1f, 80f)
                lineToRelative(-4.8f, 47.3f)
                lineToRelative(-115.3f, 49.3f)
                lineToRelative(-0.3f, 0.1f)
                lineToRelative(111.5f, 0f)
                lineToRelative(-12.8f, 146.6f)
                lineToRelative(-98.2f, 28.7f)
                lineToRelative(-98.8f, -29.2f)
                lineToRelative(-6.4f, -73.9f)
                lineToRelative(48.9f, 0f)
                lineToRelative(3.2f, 38.3f)
                lineToRelative(52.6f, 13.3f)
                lineToRelative(54.7f, -15.4f)
                lineToRelative(3.7f, -61.6f)
                lineToRelative(-166.3f, -0.5f)
                lineToRelative(0f, -0.1f)
                lineToRelative(-0.2f, 0.1f)
                lineToRelative(-3.6f, -46.3f)
                lineToRelative(112.1f, -46.7f)
                lineToRelative(6.5f, -2.7f)
                lineToRelative(-122.9f, 0f)
                lineToRelative(-5.8f, -47.3f)
                lineToRelative(242.2f, 0f)
                close()
            }
        }.build()
        return _Css3Alt!!
    }

@Suppress("ObjectPropertyName")
private var _Css3Alt: ImageVector? = null
