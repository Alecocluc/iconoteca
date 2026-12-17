package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.AlignRight: ImageVector
    get() {
        if (_AlignRight != null) {
            return _AlignRight!!
        }
        _AlignRight = ImageVector.Builder(
            name = "AlignRight",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(448f, 64f)
                curveToRelative(0f, 17.7f, -14.3f, 32f, -32f, 32f)
                lineTo(192f, 96f)
                curveToRelative(-17.7f, 0f, -32f, -14.3f, -32f, -32f)
                reflectiveCurveToRelative(14.3f, -32f, 32f, -32f)
                lineToRelative(224f, 0f)
                curveToRelative(17.7f, 0f, 32f, 14.3f, 32f, 32f)
                close()
                moveToRelative(0f, 256f)
                curveToRelative(0f, 17.7f, -14.3f, 32f, -32f, 32f)
                lineToRelative(-224f, 0f)
                curveToRelative(-17.7f, 0f, -32f, -14.3f, -32f, -32f)
                reflectiveCurveToRelative(14.3f, -32f, 32f, -32f)
                lineToRelative(224f, 0f)
                curveToRelative(17.7f, 0f, 32f, 14.3f, 32f, 32f)
                close()
                moveTo(0f, 192f)
                curveToRelative(0f, -17.7f, 14.3f, -32f, 32f, -32f)
                lineToRelative(384f, 0f)
                curveToRelative(17.7f, 0f, 32f, 14.3f, 32f, 32f)
                reflectiveCurveToRelative(-14.3f, 32f, -32f, 32f)
                lineTo(32f, 224f)
                curveToRelative(-17.7f, 0f, -32f, -14.3f, -32f, -32f)
                close()
                moveTo(448f, 448f)
                curveToRelative(0f, 17.7f, -14.3f, 32f, -32f, 32f)
                lineTo(32f, 480f)
                curveToRelative(-17.7f, 0f, -32f, -14.3f, -32f, -32f)
                reflectiveCurveToRelative(14.3f, -32f, 32f, -32f)
                lineToRelative(384f, 0f)
                curveToRelative(17.7f, 0f, 32f, 14.3f, 32f, 32f)
                close()
            }
        }.build()
        return _AlignRight!!
    }

@Suppress("ObjectPropertyName")
private var _AlignRight: ImageVector? = null
