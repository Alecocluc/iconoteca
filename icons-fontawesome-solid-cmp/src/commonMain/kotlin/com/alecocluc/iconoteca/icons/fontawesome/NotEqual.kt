package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.NotEqual: ImageVector
    get() {
        if (_NotEqual != null) {
            return _NotEqual!!
        }
        _NotEqual = ImageVector.Builder(
            name = "NotEqual",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(378.6f, 81.8f)
                curveToRelative(9.8f, -14.7f, 5.8f, -34.6f, -8.9f, -44.4f)
                reflectiveCurveToRelative(-34.6f, -5.8f, -44.4f, 8.9f)
                lineTo(270.9f, 128f)
                lineTo(32f, 128f)
                curveToRelative(-17.7f, 0f, -32f, 14.3f, -32f, 32f)
                reflectiveCurveToRelative(14.3f, 32f, 32f, 32f)
                lineToRelative(196.2f, 0f)
                lineToRelative(-85.3f, 128f)
                lineToRelative(-110.9f, 0f)
                curveToRelative(-17.7f, 0f, -32f, 14.3f, -32f, 32f)
                reflectiveCurveToRelative(14.3f, 32f, 32f, 32f)
                lineToRelative(68.2f, 0f)
                lineToRelative(-30.8f, 46.2f)
                curveToRelative(-9.8f, 14.7f, -5.8f, 34.6f, 8.9f, 44.4f)
                reflectiveCurveToRelative(34.6f, 5.8f, 44.4f, -8.9f)
                lineTo(177.1f, 384f)
                lineTo(416f, 384f)
                curveToRelative(17.7f, 0f, 32f, -14.3f, 32f, -32f)
                reflectiveCurveToRelative(-14.3f, -32f, -32f, -32f)
                lineToRelative(-196.2f, 0f)
                lineToRelative(85.3f, -128f)
                lineToRelative(110.9f, 0f)
                curveToRelative(17.7f, 0f, 32f, -14.3f, 32f, -32f)
                reflectiveCurveToRelative(-14.3f, -32f, -32f, -32f)
                lineToRelative(-68.2f, 0f)
                lineToRelative(30.8f, -46.2f)
                close()
            }
        }.build()
        return _NotEqual!!
    }

@Suppress("ObjectPropertyName")
private var _NotEqual: ImageVector? = null
