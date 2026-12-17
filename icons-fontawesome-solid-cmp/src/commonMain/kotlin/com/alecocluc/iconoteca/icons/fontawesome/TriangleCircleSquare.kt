package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.TriangleCircleSquare: ImageVector
    get() {
        if (_TriangleCircleSquare != null) {
            return _TriangleCircleSquare!!
        }
        _TriangleCircleSquare = ImageVector.Builder(
            name = "TriangleCircleSquare",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(256f, 0f)
                curveToRelative(11.2f, 0f, 21.7f, 5.9f, 27.4f, 15.5f)
                lineToRelative(96f, 160f)
                curveToRelative(5.9f, 9.9f, 6.1f, 22.2f, 0.4f, 32.2f)
                reflectiveCurveTo(363.5f, 224f, 352f, 224f)
                lineToRelative(-192f, 0f)
                curveToRelative(-11.5f, 0f, -22.2f, -6.2f, -27.8f, -16.2f)
                reflectiveCurveToRelative(-5.5f, -22.3f, 0.4f, -32.2f)
                lineToRelative(96f, -160f)
                curveTo(234.3f, 5.9f, 244.8f, 0f, 256f, 0f)
                close()
                moveTo(128f, 272f)
                arcToRelative(112f, 112f, 0f, true, true, 0f, 224f)
                arcToRelative(112f, 112f, 0f, true, true, 0f, -224f)
                close()
                moveToRelative(200f, 16f)
                lineToRelative(112f, 0f)
                curveToRelative(22.1f, 0f, 40f, 17.9f, 40f, 40f)
                lineToRelative(0f, 112f)
                curveToRelative(0f, 22.1f, -17.9f, 40f, -40f, 40f)
                lineToRelative(-112f, 0f)
                curveToRelative(-22.1f, 0f, -40f, -17.9f, -40f, -40f)
                lineToRelative(0f, -112f)
                curveToRelative(0f, -22.1f, 17.9f, -40f, 40f, -40f)
                close()
            }
        }.build()
        return _TriangleCircleSquare!!
    }

@Suppress("ObjectPropertyName")
private var _TriangleCircleSquare: ImageVector? = null
