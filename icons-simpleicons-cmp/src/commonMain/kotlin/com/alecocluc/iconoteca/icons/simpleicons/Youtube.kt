package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Youtube: ImageVector
    get() {
        if (_Youtube != null) {
            return _Youtube!!
        }
        _Youtube = ImageVector.Builder(
            name = "Youtube",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(23.498f, 6.186f)
                arcToRelative(3.016f, 3.016f, 0f, false, false, -2.122f, -2.136f)
                curveTo(19.505f, 3.545f, 12f, 3.545f, 12f, 3.545f)
                reflectiveCurveToRelative(-7.505f, 0f, -9.377f, 0.505f)
                arcTo(3.017f, 3.017f, 0f, false, false, 0.502f, 6.186f)
                curveTo(0f, 8.07f, 0f, 12f, 0f, 12f)
                reflectiveCurveToRelative(0f, 3.93f, 0.502f, 5.814f)
                arcToRelative(3.016f, 3.016f, 0f, false, false, 2.122f, 2.136f)
                curveToRelative(1.871f, 0.505f, 9.376f, 0.505f, 9.376f, 0.505f)
                reflectiveCurveToRelative(7.505f, 0f, 9.377f, -0.505f)
                arcToRelative(3.015f, 3.015f, 0f, false, false, 2.122f, -2.136f)
                curveTo(24f, 15.93f, 24f, 12f, 24f, 12f)
                reflectiveCurveToRelative(0f, -3.93f, -0.502f, -5.814f)
                close()
                moveTo(9.545f, 15.568f)
                verticalLineTo(8.432f)
                lineTo(15.818f, 12f)
                lineToRelative(-6.273f, 3.568f)
                close()
            }
        }.build()
        return _Youtube!!
    }

@Suppress("ObjectPropertyName")
private var _Youtube: ImageVector? = null
