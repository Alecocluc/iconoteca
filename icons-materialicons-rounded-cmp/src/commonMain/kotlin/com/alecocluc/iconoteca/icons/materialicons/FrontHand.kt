package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.FrontHand: ImageVector
    get() {
        if (_FrontHand != null) {
            return _FrontHand!!
        }
        _FrontHand = ImageVector.Builder(
            name = "FrontHand",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18.5f, 14.5f)
                curveToRelative(0f, 0.28f, -0.22f, 0.5f, -0.5f, 0.5f)
                curveToRelative(-1.51f, 0f, -2.77f, 1.12f, -2.97f, 2.58f)
                curveToRelative(-0.03f, 0.24f, -0.25f, 0.42f, -0.49f, 0.42f)
                curveToRelative(-0.3f, 0f, -0.54f, -0.27f, -0.5f, -0.57f)
                arcToRelative(4.03f, 4.03f, 0f, false, true, 3.46f, -3.4f)
                verticalLineTo(3.25f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -2.5f, 0f)
                verticalLineToRelative(7.25f)
                curveToRelative(0f, 0.28f, -0.22f, 0.5f, -0.5f, 0.5f)
                reflectiveCurveToRelative(-0.5f, -0.22f, -0.5f, -0.5f)
                verticalLineTo(1.25f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -2.5f, 0f)
                verticalLineToRelative(9.25f)
                curveToRelative(0f, 0.28f, -0.22f, 0.5f, -0.5f, 0.5f)
                reflectiveCurveToRelative(-0.5f, -0.22f, -0.5f, -0.5f)
                verticalLineTo(2.75f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -2.5f, 0f)
                verticalLineToRelative(8.75f)
                curveToRelative(0f, 0.28f, -0.22f, 0.5f, -0.5f, 0.5f)
                reflectiveCurveToRelative(-0.5f, -0.22f, -0.5f, -0.5f)
                verticalLineTo(5.75f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -2.5f, 0f)
                verticalLineToRelative(10f)
                curveToRelative(0f, 4.56f, 3.69f, 8.25f, 8.25f, 8.25f)
                reflectiveCurveTo(21f, 20.31f, 21f, 15.75f)
                verticalLineToRelative(-6.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -2.5f, 0f)
                verticalLineToRelative(5.25f)
                close()
            }
        }.build()
        return _FrontHand!!
    }

@Suppress("ObjectPropertyName")
private var _FrontHand: ImageVector? = null
