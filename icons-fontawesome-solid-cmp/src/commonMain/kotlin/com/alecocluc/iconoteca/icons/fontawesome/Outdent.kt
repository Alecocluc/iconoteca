package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Outdent: ImageVector
    get() {
        if (_Outdent != null) {
            return _Outdent!!
        }
        _Outdent = ImageVector.Builder(
            name = "Outdent",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0.4f, 64f)
                curveToRelative(0f, -17.7f, 14.3f, -32f, 32f, -32f)
                lineToRelative(384f, 0f)
                curveToRelative(17.7f, 0f, 32f, 14.3f, 32f, 32f)
                reflectiveCurveToRelative(-14.3f, 32f, -32f, 32f)
                lineToRelative(-384f, 0f)
                curveTo(14.8f, 96f, 0.4f, 81.7f, 0.4f, 64f)
                close()
                moveToRelative(192f, 128f)
                curveToRelative(0f, -17.7f, 14.3f, -32f, 32f, -32f)
                lineToRelative(192f, 0f)
                curveToRelative(17.7f, 0f, 32f, 14.3f, 32f, 32f)
                reflectiveCurveToRelative(-14.3f, 32f, -32f, 32f)
                lineToRelative(-192f, 0f)
                curveToRelative(-17.7f, 0f, -32f, -14.3f, -32f, -32f)
                close()
                moveToRelative(32f, 96f)
                lineToRelative(192f, 0f)
                curveToRelative(17.7f, 0f, 32f, 14.3f, 32f, 32f)
                reflectiveCurveToRelative(-14.3f, 32f, -32f, 32f)
                lineToRelative(-192f, 0f)
                curveToRelative(-17.7f, 0f, -32f, -14.3f, -32f, -32f)
                reflectiveCurveToRelative(14.3f, -32f, 32f, -32f)
                close()
                moveTo(0.4f, 448f)
                curveToRelative(0f, -17.7f, 14.3f, -32f, 32f, -32f)
                lineToRelative(384f, 0f)
                curveToRelative(17.7f, 0f, 32f, 14.3f, 32f, 32f)
                reflectiveCurveToRelative(-14.3f, 32f, -32f, 32f)
                lineToRelative(-384f, 0f)
                curveToRelative(-17.7f, 0f, -32f, -14.3f, -32f, -32f)
                close()
                moveTo(0.7f, 268.6f)
                curveToRelative(-8.2f, -6.4f, -8.2f, -18.9f, 0f, -25.3f)
                lineToRelative(101.9f, -79.3f)
                curveToRelative(10.5f, -8.2f, 25.8f, -0.7f, 25.8f, 12.6f)
                lineToRelative(0f, 158.6f)
                curveToRelative(0f, 13.3f, -15.3f, 20.8f, -25.8f, 12.6f)
                lineTo(0.7f, 268.6f)
                close()
            }
        }.build()
        return _Outdent!!
    }

@Suppress("ObjectPropertyName")
private var _Outdent: ImageVector? = null
