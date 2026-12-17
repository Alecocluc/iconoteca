package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Oneplus: ImageVector
    get() {
        if (_Oneplus != null) {
            return _Oneplus!!
        }
        _Oneplus = ImageVector.Builder(
            name = "Oneplus",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 3.74f)
                verticalLineTo(24f)
                horizontalLineToRelative(20.26f)
                verticalLineTo(12.428f)
                horizontalLineToRelative(-2.256f)
                verticalLineToRelative(9.317f)
                horizontalLineTo(2.254f)
                verticalLineTo(5.995f)
                horizontalLineToRelative(9.318f)
                verticalLineTo(3.742f)
                close()
                moveTo(18.004f, 0f)
                verticalLineToRelative(3.74f)
                horizontalLineToRelative(-3.758f)
                verticalLineToRelative(2.256f)
                horizontalLineToRelative(3.758f)
                verticalLineToRelative(3.758f)
                horizontalLineToRelative(2.255f)
                verticalLineTo(5.996f)
                horizontalLineTo(24f)
                verticalLineTo(3.74f)
                horizontalLineToRelative(-3.758f)
                verticalLineTo(0f)
                close()
                moveToRelative(-6.45f, 18.756f)
                verticalLineTo(8.862f)
                horizontalLineTo(9.562f)
                curveToRelative(0f, 0.682f, -0.228f, 1.189f, -0.577f, 1.504f)
                curveToRelative(-0.367f, 0.297f, -0.91f, 0.437f, -1.556f, 0.437f)
                horizontalLineToRelative(-0.245f)
                verticalLineToRelative(1.625f)
                horizontalLineToRelative(2.133f)
                verticalLineToRelative(6.31f)
                horizontalLineToRelative(2.237f)
                close()
            }
        }.build()
        return _Oneplus!!
    }

@Suppress("ObjectPropertyName")
private var _Oneplus: ImageVector? = null
