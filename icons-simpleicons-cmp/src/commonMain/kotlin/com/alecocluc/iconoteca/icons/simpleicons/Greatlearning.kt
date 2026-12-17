package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Greatlearning: ImageVector
    get() {
        if (_Greatlearning != null) {
            return _Greatlearning!!
        }
        _Greatlearning = ImageVector.Builder(
            name = "Greatlearning",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.373f, 0f)
                curveToRelative(-6.617f, 0f, -12f, 5.383f, -12f, 12f)
                reflectiveCurveToRelative(5.383f, 12f, 12f, 12f)
                horizontalLineToRelative(0.856f)
                curveToRelative(0.958f, -1.175f, 1.911f, -2.354f, 2.867f, -3.531f)
                horizontalLineToRelative(-3.723f)
                curveToRelative(-4.669f, 0f, -8.469f, -3.8f, -8.469f, -8.469f)
                curveToRelative(0f, -4.67f, 3.8f, -8.469f, 8.469f, -8.469f)
                horizontalLineToRelative(4.375f)
                lineTo(21.615f, 0f)
                close()
                moveToRelative(3.723f, 20.469f)
                lineToRelative(3.531f, -4.354f)
                verticalLineToRelative(-6.013f)
                horizontalLineToRelative(-7.502f)
                lineToRelative(-2.861f, 3.533f)
                horizontalLineToRelative(6.832f)
                close()
            }
        }.build()
        return _Greatlearning!!
    }

@Suppress("ObjectPropertyName")
private var _Greatlearning: ImageVector? = null
