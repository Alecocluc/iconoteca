package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.ExpandCircleDown: ImageVector
    get() {
        if (_ExpandCircleDown != null) {
            return _ExpandCircleDown!!
        }
        _ExpandCircleDown = ImageVector.Builder(
            name = "ExpandCircleDown",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 2f)
                curveTo(6.48f, 2f, 2f, 6.48f, 2f, 12f)
                reflectiveCurveToRelative(4.48f, 10f, 10f, 10f)
                reflectiveCurveToRelative(10f, -4.48f, 10f, -10f)
                reflectiveCurveTo(17.52f, 2f, 12f, 2f)
                close()
                moveToRelative(3.79f, 9.71f)
                lineToRelative(-3.08f, 3.08f)
                curveToRelative(-0.39f, 0.39f, -1.02f, 0.39f, -1.42f, 0f)
                lineToRelative(-3.08f, -3.08f)
                curveToRelative(-0.39f, -0.39f, -0.39f, -1.03f, 0f, -1.42f)
                arcToRelative(0.996f, 0.996f, 0f, false, true, 1.41f, 0f)
                lineTo(12f, 12.67f)
                lineToRelative(2.38f, -2.38f)
                arcToRelative(0.996f, 0.996f, 0f, false, true, 1.41f, 0f)
                curveToRelative(0.39f, 0.39f, 0.39f, 1.03f, 0f, 1.42f)
                close()
            }
        }.build()
        return _ExpandCircleDown!!
    }

@Suppress("ObjectPropertyName")
private var _ExpandCircleDown: ImageVector? = null
