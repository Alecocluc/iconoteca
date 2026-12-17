package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Monument: ImageVector
    get() {
        if (_Monument != null) {
            return _Monument!!
        }
        _Monument = ImageVector.Builder(
            name = "Monument",
            defaultWidth = 384.dp,
            defaultHeight = 512.dp,
            viewportWidth = 384f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(209f, -33f)
                curveToRelative(-9.4f, -9.4f, -24.6f, -9.4f, -33.9f, 0f)
                lineTo(95f, 47f)
                curveToRelative(-4.1f, 4.1f, -6.5f, 9.4f, -7f, 15.1f)
                lineTo(58.4f, 448f)
                lineTo(48f, 448f)
                curveToRelative(-17.7f, 0f, -32f, 14.3f, -32f, 32f)
                reflectiveCurveToRelative(14.3f, 32f, 32f, 32f)
                lineToRelative(288f, 0f)
                curveToRelative(17.7f, 0f, 32f, -14.3f, 32f, -32f)
                reflectiveCurveToRelative(-14.3f, -32f, -32f, -32f)
                lineToRelative(-10.4f, 0f)
                lineToRelative(-29.7f, -385.8f)
                curveToRelative(-0.4f, -5.7f, -2.9f, -11.1f, -7f, -15.1f)
                lineTo(209f, -33f)
                close()
                moveTo(128f, 296f)
                curveToRelative(0f, -13.3f, 10.7f, -24f, 24f, -24f)
                lineToRelative(80f, 0f)
                curveToRelative(13.3f, 0f, 24f, 10.7f, 24f, 24f)
                reflectiveCurveToRelative(-10.7f, 24f, -24f, 24f)
                lineToRelative(-80f, 0f)
                curveToRelative(-13.3f, 0f, -24f, -10.7f, -24f, -24f)
                close()
            }
        }.build()
        return _Monument!!
    }

@Suppress("ObjectPropertyName")
private var _Monument: ImageVector? = null
