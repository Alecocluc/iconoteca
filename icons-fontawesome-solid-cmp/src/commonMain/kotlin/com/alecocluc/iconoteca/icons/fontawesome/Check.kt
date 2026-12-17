package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Check: ImageVector
    get() {
        if (_Check != null) {
            return _Check!!
        }
        _Check = ImageVector.Builder(
            name = "Check",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(434.8f, 70.1f)
                curveToRelative(14.3f, 10.4f, 17.5f, 30.4f, 7.1f, 44.7f)
                lineToRelative(-256f, 352f)
                curveToRelative(-5.5f, 7.6f, -14f, 12.3f, -23.4f, 13.1f)
                reflectiveCurveToRelative(-18.5f, -2.7f, -25.1f, -9.3f)
                lineToRelative(-128f, -128f)
                curveToRelative(-12.5f, -12.5f, -12.5f, -32.8f, 0f, -45.3f)
                reflectiveCurveToRelative(32.8f, -12.5f, 45.3f, 0f)
                lineToRelative(101.5f, 101.5f)
                lineToRelative(234f, -321.7f)
                curveToRelative(10.4f, -14.3f, 30.4f, -17.5f, 44.7f, -7.1f)
                close()
            }
        }.build()
        return _Check!!
    }

@Suppress("ObjectPropertyName")
private var _Check: ImageVector? = null
