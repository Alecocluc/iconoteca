package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Dictionarydotcom: ImageVector
    get() {
        if (_Dictionarydotcom != null) {
            return _Dictionarydotcom!!
        }
        _Dictionarydotcom = ImageVector.Builder(
            name = "Dictionarydotcom",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.894f, 0.087f)
                lineTo(1.043f, 0f)
                arcToRelative(0.3f, 0.3f, 0f, false, false, -0.305f, 0.293f)
                verticalLineTo(18.97f)
                arcToRelative(0.331f, 0.331f, 0f, false, false, 0.166f, 0.28f)
                lineToRelative(8.13f, 4.713f)
                arcToRelative(0.268f, 0.268f, 0f, false, false, 0.364f, -0.092f)
                arcToRelative(0.27f, 0.27f, 0f, false, false, 0.038f, -0.138f)
                verticalLineTo(6.275f)
                arcToRelative(0.33f, 0.33f, 0f, false, false, -0.176f, -0.292f)
                lineTo(4.944f, 3.625f)
                arcToRelative(0.173f, 0.173f, 0f, false, true, -0.084f, -0.21f)
                arcToRelative(0.173f, 0.173f, 0f, false, true, 0.197f, -0.112f)
                lineToRelative(7.804f, 1.333f)
                arcToRelative(0.31f, 0.31f, 0f, false, true, 0.252f, 0.302f)
                verticalLineToRelative(15.717f)
                arcToRelative(0.307f, 0.307f, 0f, false, false, 0.309f, 0.308f)
                horizontalLineToRelative(0.035f)
                curveToRelative(5.781f, -0.645f, 9.72f, -4.693f, 9.804f, -10.308f)
                curveToRelative(0.078f, -6.28f, -4.595f, -10.48f, -11.367f, -10.568f)
                close()
            }
        }.build()
        return _Dictionarydotcom!!
    }

@Suppress("ObjectPropertyName")
private var _Dictionarydotcom: ImageVector? = null
