package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Istio: ImageVector
    get() {
        if (_Istio != null) {
            return _Istio!!
        }
        _Istio = ImageVector.Builder(
            name = "Istio",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 21f)
                lineTo(20f, 21f)
                lineTo(10f, 24f)
                close()
                moveTo(4f, 20f)
                lineTo(10f, 19f)
                lineTo(10f, 8f)
                close()
                moveTo(11f, 19f)
                lineTo(20f, 20f)
                lineTo(11f, 0f)
                close()
            }
        }.build()
        return _Istio!!
    }

@Suppress("ObjectPropertyName")
private var _Istio: ImageVector? = null
