package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Braintree: ImageVector
    get() {
        if (_Braintree != null) {
            return _Braintree!!
        }
        _Braintree = ImageVector.Builder(
            name = "Braintree",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.276f, 20.482f)
                horizontalLineToRelative(4.717f)
                curveToRelative(3.641f, 0f, 5.462f, -1.2f, 5.462f, -3.517f)
                curveToRelative(0f, -2.275f, -1.945f, -3.517f, -5.752f, -3.517f)
                horizontalLineTo(8.276f)
                close()
                moveToRelative(0f, -16.965f)
                verticalLineToRelative(6.538f)
                horizontalLineToRelative(4.138f)
                curveToRelative(3.103f, 0f, 4.717f, -1.159f, 4.717f, -3.269f)
                curveToRelative(0f, -2.152f, -1.655f, -3.269f, -4.759f, -3.269f)
                close()
                moveTo(1.696f, 24f)
                verticalLineToRelative(-3.518f)
                horizontalLineTo(4.47f)
                verticalLineTo(3.517f)
                horizontalLineTo(1.697f)
                verticalLineTo(0f)
                horizontalLineToRelative(11.089f)
                curveToRelative(5.09f, 0f, 8.193f, 2.358f, 8.193f, 6.455f)
                curveToRelative(0f, 2.69f, -1.572f, 4.345f, -3.558f, 5.131f)
                curveToRelative(2.855f, 0.787f, 4.882f, 2.814f, 4.882f, 5.586f)
                curveToRelative(0f, 4.386f, -3.393f, 6.828f, -8.938f, 6.828f)
                horizontalLineTo(1.697f)
            }
        }.build()
        return _Braintree!!
    }

@Suppress("ObjectPropertyName")
private var _Braintree: ImageVector? = null
