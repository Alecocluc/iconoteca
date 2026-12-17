package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.PenToSquare: ImageVector
    get() {
        if (_PenToSquare != null) {
            return _PenToSquare!!
        }
        _PenToSquare = ImageVector.Builder(
            name = "PenToSquare",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(471.6f, 21.7f)
                curveToRelative(-21.9f, -21.9f, -57.3f, -21.9f, -79.2f, 0f)
                lineTo(368f, 46.1f)
                lineTo(465.9f, 144f)
                lineTo(490.3f, 119.6f)
                curveToRelative(21.9f, -21.9f, 21.9f, -57.3f, 0f, -79.2f)
                lineTo(471.6f, 21.7f)
                close()
                moveToRelative(-299.2f, 220f)
                curveToRelative(-6.1f, 6.1f, -10.8f, 13.6f, -13.5f, 21.9f)
                lineToRelative(-29.6f, 88.8f)
                curveToRelative(-2.9f, 8.6f, -0.6f, 18.1f, 5.8f, 24.6f)
                reflectiveCurveToRelative(15.9f, 8.7f, 24.6f, 5.8f)
                lineToRelative(88.8f, -29.6f)
                curveToRelative(8.2f, -2.7f, 15.7f, -7.4f, 21.9f, -13.5f)
                lineTo(432f, 177.9f)
                lineTo(334.1f, 80f)
                lineTo(172.4f, 241.7f)
                close()
                moveTo(96f, 64f)
                curveTo(43f, 64f, 0f, 107f, 0f, 160f)
                lineTo(0f, 416f)
                curveToRelative(0f, 53f, 43f, 96f, 96f, 96f)
                lineToRelative(256f, 0f)
                curveToRelative(53f, 0f, 96f, -43f, 96f, -96f)
                lineToRelative(0f, -96f)
                curveToRelative(0f, -17.7f, -14.3f, -32f, -32f, -32f)
                reflectiveCurveToRelative(-32f, 14.3f, -32f, 32f)
                lineToRelative(0f, 96f)
                curveToRelative(0f, 17.7f, -14.3f, 32f, -32f, 32f)
                lineTo(96f, 448f)
                curveToRelative(-17.7f, 0f, -32f, -14.3f, -32f, -32f)
                lineToRelative(0f, -256f)
                curveToRelative(0f, -17.7f, 14.3f, -32f, 32f, -32f)
                lineToRelative(96f, 0f)
                curveToRelative(17.7f, 0f, 32f, -14.3f, 32f, -32f)
                reflectiveCurveToRelative(-14.3f, -32f, -32f, -32f)
                lineTo(96f, 64f)
                close()
            }
        }.build()
        return _PenToSquare!!
    }

@Suppress("ObjectPropertyName")
private var _PenToSquare: ImageVector? = null
