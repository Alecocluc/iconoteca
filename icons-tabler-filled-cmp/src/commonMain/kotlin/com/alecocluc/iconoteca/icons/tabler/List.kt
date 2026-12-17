package com.alecocluc.iconoteca.icons.tabler

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Tabler.Filled.List: ImageVector
    get() {
        if (_List != null) {
            return _List!!
        }
        _List = ImageVector.Builder(
            name = "List",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21f, 6f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineToRelative(-10f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                horizontalLineToRelative(10f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21f, 12f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineToRelative(-10f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -2f)
                horizontalLineToRelative(10f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21f, 18f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineToRelative(-10f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -2f)
                horizontalLineToRelative(10f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7f, 5.995f)
                verticalLineToRelative(0.02f)
                curveToRelative(0f, 1.099f, -0.895f, 1.99f, -2f, 1.99f)
                reflectiveCurveToRelative(-2f, -0.891f, -2f, -1.99f)
                verticalLineToRelative(-0.02f)
                curveToRelative(0f, -1.099f, 0.895f, -1.99f, 2f, -1.99f)
                reflectiveCurveToRelative(2f, 0.891f, 2f, 1.99f)
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7f, 11.995f)
                verticalLineToRelative(0.02f)
                curveToRelative(0f, 1.099f, -0.895f, 1.99f, -2f, 1.99f)
                reflectiveCurveToRelative(-2f, -0.891f, -2f, -1.99f)
                verticalLineToRelative(-0.02f)
                curveToRelative(0f, -1.099f, 0.895f, -1.99f, 2f, -1.99f)
                reflectiveCurveToRelative(2f, 0.891f, 2f, 1.99f)
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7f, 17.995f)
                verticalLineToRelative(0.02f)
                curveToRelative(0f, 1.099f, -0.895f, 1.99f, -2f, 1.99f)
                reflectiveCurveToRelative(-2f, -0.891f, -2f, -1.99f)
                verticalLineToRelative(-0.02f)
                curveToRelative(0f, -1.099f, 0.895f, -1.99f, 2f, -1.99f)
                reflectiveCurveToRelative(2f, 0.891f, 2f, 1.99f)
            }
        }.build()
        return _List!!
    }

@Suppress("ObjectPropertyName")
private var _List: ImageVector? = null
