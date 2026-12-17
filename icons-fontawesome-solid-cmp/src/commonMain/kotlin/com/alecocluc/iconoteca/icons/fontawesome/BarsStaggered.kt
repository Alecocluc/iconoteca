package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.BarsStaggered: ImageVector
    get() {
        if (_BarsStaggered != null) {
            return _BarsStaggered!!
        }
        _BarsStaggered = ImageVector.Builder(
            name = "BarsStaggered",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 96f)
                curveTo(0f, 78.3f, 14.3f, 64f, 32f, 64f)
                lineToRelative(384f, 0f)
                curveToRelative(17.7f, 0f, 32f, 14.3f, 32f, 32f)
                reflectiveCurveToRelative(-14.3f, 32f, -32f, 32f)
                lineTo(32f, 128f)
                curveTo(14.3f, 128f, 0f, 113.7f, 0f, 96f)
                close()
                moveTo(64f, 256f)
                curveToRelative(0f, -17.7f, 14.3f, -32f, 32f, -32f)
                lineToRelative(384f, 0f)
                curveToRelative(17.7f, 0f, 32f, 14.3f, 32f, 32f)
                reflectiveCurveToRelative(-14.3f, 32f, -32f, 32f)
                lineTo(96f, 288f)
                curveToRelative(-17.7f, 0f, -32f, -14.3f, -32f, -32f)
                close()
                moveTo(448f, 416f)
                curveToRelative(0f, 17.7f, -14.3f, 32f, -32f, 32f)
                lineTo(32f, 448f)
                curveToRelative(-17.7f, 0f, -32f, -14.3f, -32f, -32f)
                reflectiveCurveToRelative(14.3f, -32f, 32f, -32f)
                lineToRelative(384f, 0f)
                curveToRelative(17.7f, 0f, 32f, 14.3f, 32f, 32f)
                close()
            }
        }.build()
        return _BarsStaggered!!
    }

@Suppress("ObjectPropertyName")
private var _BarsStaggered: ImageVector? = null
