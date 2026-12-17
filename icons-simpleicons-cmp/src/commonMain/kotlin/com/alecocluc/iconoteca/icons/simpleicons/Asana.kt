package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Asana: ImageVector
    get() {
        if (_Asana != null) {
            return _Asana!!
        }
        _Asana = ImageVector.Builder(
            name = "Asana",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18.78f, 12.653f)
                curveToRelative(-2.882f, 0f, -5.22f, 2.336f, -5.22f, 5.22f)
                reflectiveCurveToRelative(2.338f, 5.22f, 5.22f, 5.22f)
                reflectiveCurveToRelative(5.22f, -2.34f, 5.22f, -5.22f)
                reflectiveCurveToRelative(-2.336f, -5.22f, -5.22f, -5.22f)
                close()
                moveToRelative(-13.56f, 0f)
                curveToRelative(-2.88f, 0f, -5.22f, 2.337f, -5.22f, 5.22f)
                reflectiveCurveToRelative(2.338f, 5.22f, 5.22f, 5.22f)
                reflectiveCurveToRelative(5.22f, -2.338f, 5.22f, -5.22f)
                reflectiveCurveToRelative(-2.336f, -5.22f, -5.22f, -5.22f)
                close()
                moveToRelative(12f, -6.525f)
                curveToRelative(0f, 2.883f, -2.337f, 5.22f, -5.22f, 5.22f)
                curveToRelative(-2.882f, 0f, -5.22f, -2.337f, -5.22f, -5.22f)
                curveToRelative(0f, -2.88f, 2.338f, -5.22f, 5.22f, -5.22f)
                curveToRelative(2.883f, 0f, 5.22f, 2.34f, 5.22f, 5.22f)
                close()
            }
        }.build()
        return _Asana!!
    }

@Suppress("ObjectPropertyName")
private var _Asana: ImageVector? = null
