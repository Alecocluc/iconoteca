package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Axios: ImageVector
    get() {
        if (_Axios != null) {
            return _Axios!!
        }
        _Axios = ImageVector.Builder(
            name = "Axios",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.0683f, 2.89968f)
                verticalLineTo(22.2973f)
                lineToRelative(-2.11399f, 1.70265f)
                verticalLineTo(7.8638f)
                horizontalLineTo(4.975f)
                lineToRelative(6.0933f, -4.96412f)
                close()
                moveTo(14.93426f, 0f)
                verticalLineToRelative(15.76724f)
                horizontalLineTo(19.025f)
                lineToRelative(-6.20044f, 5.08865f)
                verticalLineTo(1.4689f)
                lineTo(14.93426f, 0f)
                close()
            }
        }.build()
        return _Axios!!
    }

@Suppress("ObjectPropertyName")
private var _Axios: ImageVector? = null
