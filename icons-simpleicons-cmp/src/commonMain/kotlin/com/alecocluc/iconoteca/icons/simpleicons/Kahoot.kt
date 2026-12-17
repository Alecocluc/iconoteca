package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Kahoot: ImageVector
    get() {
        if (_Kahoot != null) {
            return _Kahoot!!
        }
        _Kahoot = ImageVector.Builder(
            name = "Kahoot",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20.557f, 18.87f)
                lineToRelative(2.747f, -17.513f)
                lineTo(16.174f, 0f)
                close()
                moveTo(0.696f, 2.348f)
                verticalLineToRelative(19.078f)
                lineToRelative(4.035f, 0.14f)
                lineToRelative(-0.035f, -6.679f)
                lineToRelative(2.487f, -2.4f)
                lineToRelative(2.626f, 9.078f)
                horizontalLineToRelative(3.565f)
                lineTo(10.087f, 9.722f)
                lineToRelative(4.957f, -5.444f)
                lineToRelative(-3.496f, -1.339f)
                lineTo(4.73f, 9.443f)
                verticalLineTo(1.322f)
                close()
                moveToRelative(18.295f, 17.86f)
                lineToRelative(-0.99f, 2.331f)
                lineTo(20.12f, 24f)
                lineToRelative(2.088f, -1.235f)
                lineToRelative(-0.887f, -2.556f)
                close()
            }
        }.build()
        return _Kahoot!!
    }

@Suppress("ObjectPropertyName")
private var _Kahoot: ImageVector? = null
