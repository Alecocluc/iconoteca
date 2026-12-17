package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Intuit: ImageVector
    get() {
        if (_Intuit != null) {
            return _Intuit!!
        }
        _Intuit = ImageVector.Builder(
            name = "Intuit",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.32f, 12.38f)
                curveToRelative(0f, 1.174f, 0.974f, 2.033f, 2.211f, 2.033f)
                curveToRelative(1.237f, 0f, 2.212f, -0.859f, 2.212f, -2.033f)
                verticalLineToRelative(-2.7f)
                horizontalLineToRelative(-1.198f)
                verticalLineToRelative(2.56f)
                curveToRelative(0f, 0.633f, -0.44f, 1.06f, -1.017f, 1.06f)
                reflectiveCurveToRelative(-1.017f, -0.424f, -1.017f, -1.06f)
                verticalLineTo(9.68f)
                horizontalLineToRelative(-1.198f)
                lineToRelative(0.008f, 2.699f)
                close()
                moveToRelative(7.624f, -1.619f)
                horizontalLineToRelative(1.429f)
                verticalLineToRelative(3.563f)
                horizontalLineToRelative(1.198f)
                verticalLineTo(10.76f)
                horizontalLineTo(24f)
                verticalLineTo(9.68f)
                horizontalLineToRelative(-4.056f)
                verticalLineToRelative(1.082f)
                close()
                moveTo(19.17f, 9.68f)
                horizontalLineToRelative(-1.198f)
                verticalLineToRelative(4.645f)
                horizontalLineToRelative(1.198f)
                verticalLineTo(9.679f)
                close()
                moveTo(7.482f, 10.761f)
                horizontalLineToRelative(1.43f)
                verticalLineToRelative(3.563f)
                horizontalLineToRelative(1.197f)
                verticalLineTo(10.76f)
                horizontalLineToRelative(1.428f)
                verticalLineTo(9.68f)
                horizontalLineTo(7.482f)
                verticalLineToRelative(1.082f)
                close()
                moveTo(1.198f, 9.68f)
                horizontalLineTo(0f)
                verticalLineToRelative(4.645f)
                horizontalLineToRelative(1.198f)
                verticalLineTo(9.679f)
                close()
                moveToRelative(5.653f, 1.94f)
                curveToRelative(0f, -1.174f, -0.974f, -2.032f, -2.212f, -2.032f)
                curveToRelative(-1.238f, 0f, -2.212f, 0.858f, -2.212f, 2.032f)
                verticalLineToRelative(2.705f)
                horizontalLineToRelative(1.198f)
                verticalLineToRelative(-2.56f)
                curveToRelative(0f, -0.633f, 0.44f, -1.06f, 1.017f, -1.06f)
                reflectiveCurveToRelative(1.018f, 0.425f, 1.018f, 1.06f)
                verticalLineToRelative(2.56f)
                horizontalLineToRelative(1.197f)
                lineTo(6.85f, 11.62f)
                horizontalLineToRelative(0.001f)
                close()
            }
        }.build()
        return _Intuit!!
    }

@Suppress("ObjectPropertyName")
private var _Intuit: ImageVector? = null
