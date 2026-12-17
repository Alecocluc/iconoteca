package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Expedia: ImageVector
    get() {
        if (_Expedia != null) {
            return _Expedia!!
        }
        _Expedia = ImageVector.Builder(
            name = "Expedia",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19.067f, 0f)
                horizontalLineTo(4.933f)
                arcTo(4.94f, 4.94f, 0f, false, false, 0f, 4.933f)
                verticalLineToRelative(14.134f)
                arcTo(4.932f, 4.932f, 0f, false, false, 4.933f, 24f)
                horizontalLineToRelative(14.134f)
                arcTo(4.932f, 4.932f, 0f, false, false, 24f, 19.067f)
                verticalLineTo(4.933f)
                curveTo(24.01f, 2.213f, 21.797f, 0f, 19.067f, 0f)
                close()
                moveTo(7.336f, 19.341f)
                curveToRelative(0f, 0.19f, -0.148f, 0.337f, -0.337f, 0.337f)
                horizontalLineToRelative(-2.33f)
                arcToRelative(0.333f, 0.333f, 0f, false, true, -0.337f, -0.337f)
                verticalLineToRelative(-2.33f)
                curveToRelative(0f, -0.189f, 0.148f, -0.336f, 0.337f, -0.336f)
                horizontalLineTo(7f)
                curveToRelative(0.19f, 0f, 0.337f, 0.147f, 0.337f, 0.337f)
                close()
                moveToRelative(12.121f, -1.486f)
                lineToRelative(-2.308f, 2.298f)
                curveToRelative(-0.169f, 0.168f, -0.422f, 0.053f, -0.422f, -0.2f)
                verticalLineTo(9.57f)
                lineToRelative(-6.44f, 6.44f)
                arcToRelative(0.533f, 0.533f, 0f, false, true, -0.421f, 0.17f)
                horizontalLineTo(8.169f)
                arcToRelative(0.32f, 0.32f, 0f, false, true, -0.338f, -0.338f)
                verticalLineToRelative(-1.697f)
                curveToRelative(0f, -0.2f, 0.053f, -0.316f, 0.169f, -0.422f)
                lineToRelative(6.44f, -6.44f)
                horizontalLineTo(4.058f)
                curveToRelative(-0.253f, 0f, -0.369f, -0.253f, -0.2f, -0.421f)
                lineToRelative(2.297f, -2.309f)
                curveToRelative(0.137f, -0.137f, 0.285f, -0.232f, 0.517f, -0.232f)
                horizontalLineTo(18.15f)
                curveToRelative(0.854f, 0f, 1.539f, 0.686f, 1.539f, 1.54f)
                verticalLineToRelative(11.478f)
                curveToRelative(-0.01f, 0.231f, -0.095f, 0.368f, -0.232f, 0.516f)
                close()
            }
        }.build()
        return _Expedia!!
    }

@Suppress("ObjectPropertyName")
private var _Expedia: ImageVector? = null
