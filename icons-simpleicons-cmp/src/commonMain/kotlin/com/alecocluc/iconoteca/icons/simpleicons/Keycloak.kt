package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Keycloak: ImageVector
    get() {
        if (_Keycloak != null) {
            return _Keycloak!!
        }
        _Keycloak = ImageVector.Builder(
            name = "Keycloak",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(18.742f, 1.182f)
                lineToRelative(-12.493f, 0.002f)
                curveTo(4.155f, 4.784f, 2.079f, 8.393f, 0f, 12.002f)
                curveToRelative(2.071f, 3.612f, 4.162f, 7.214f, 6.252f, 10.816f)
                lineToRelative(12.49f, -0.004f)
                lineToRelative(3.089f, -5.404f)
                horizontalLineToRelative(2.158f)
                verticalLineToRelative(-0.002f)
                horizontalLineTo(24f)
                lineTo(23.996f, 6.59f)
                horizontalLineToRelative(-2.168f)
                close()
                moveTo(8.327f, 4.792f)
                horizontalLineToRelative(2.081f)
                lineToRelative(1.04f, 1.8f)
                lineToRelative(-3.12f, 5.413f)
                lineToRelative(3.117f, 5.403f)
                lineToRelative(-1.035f, 1.81f)
                horizontalLineTo(8.327f)
                arcToRelative(2047.566f, 2047.566f, 0f, false, false, -4.168f, -7.204f)
                curveTo(5.547f, 9.606f, 6.937f, 7.2f, 8.327f, 4.792f)
                close()
                moveToRelative(6.241f, 0f)
                lineToRelative(2.086f, 0.003f)
                curveToRelative(1.393f, 2.405f, 2.78f, 4.813f, 4.166f, 7.222f)
                lineToRelative(-4.167f, 7.2f)
                horizontalLineToRelative(-2.08f)
                curveToRelative(-0.382f, -0.562f, -1.038f, -1.808f, -1.038f, -1.808f)
                lineToRelative(3.123f, -5.405f)
                lineToRelative(-3.124f, -5.413f)
                close()
            }
        }.build()
        return _Keycloak!!
    }

@Suppress("ObjectPropertyName")
private var _Keycloak: ImageVector? = null
