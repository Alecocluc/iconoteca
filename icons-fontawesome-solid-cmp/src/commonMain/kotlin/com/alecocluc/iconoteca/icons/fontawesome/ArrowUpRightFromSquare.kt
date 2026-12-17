package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.ArrowUpRightFromSquare: ImageVector
    get() {
        if (_ArrowUpRightFromSquare != null) {
            return _ArrowUpRightFromSquare!!
        }
        _ArrowUpRightFromSquare = ImageVector.Builder(
            name = "ArrowUpRightFromSquare",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(320f, 0f)
                curveToRelative(-17.7f, 0f, -32f, 14.3f, -32f, 32f)
                reflectiveCurveToRelative(14.3f, 32f, 32f, 32f)
                lineToRelative(82.7f, 0f)
                lineToRelative(-201.4f, 201.4f)
                curveToRelative(-12.5f, 12.5f, -12.5f, 32.8f, 0f, 45.3f)
                reflectiveCurveToRelative(32.8f, 12.5f, 45.3f, 0f)
                lineTo(448f, 109.3f)
                lineTo(448f, 192f)
                curveToRelative(0f, 17.7f, 14.3f, 32f, 32f, 32f)
                reflectiveCurveToRelative(32f, -14.3f, 32f, -32f)
                lineToRelative(0f, -160f)
                curveToRelative(0f, -17.7f, -14.3f, -32f, -32f, -32f)
                lineTo(320f, 0f)
                close()
                moveTo(80f, 96f)
                curveTo(35.8f, 96f, 0f, 131.8f, 0f, 176f)
                lineTo(0f, 432f)
                curveToRelative(0f, 44.2f, 35.8f, 80f, 80f, 80f)
                lineToRelative(256f, 0f)
                curveToRelative(44.2f, 0f, 80f, -35.8f, 80f, -80f)
                lineToRelative(0f, -80f)
                curveToRelative(0f, -17.7f, -14.3f, -32f, -32f, -32f)
                reflectiveCurveToRelative(-32f, 14.3f, -32f, 32f)
                lineToRelative(0f, 80f)
                curveToRelative(0f, 8.8f, -7.2f, 16f, -16f, 16f)
                lineTo(80f, 448f)
                curveToRelative(-8.8f, 0f, -16f, -7.2f, -16f, -16f)
                lineToRelative(0f, -256f)
                curveToRelative(0f, -8.8f, 7.2f, -16f, 16f, -16f)
                lineToRelative(80f, 0f)
                curveToRelative(17.7f, 0f, 32f, -14.3f, 32f, -32f)
                reflectiveCurveToRelative(-14.3f, -32f, -32f, -32f)
                lineTo(80f, 96f)
                close()
            }
        }.build()
        return _ArrowUpRightFromSquare!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowUpRightFromSquare: ImageVector? = null
