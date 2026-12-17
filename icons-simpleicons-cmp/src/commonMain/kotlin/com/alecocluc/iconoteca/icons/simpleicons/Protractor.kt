package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Protractor: ImageVector
    get() {
        if (_Protractor != null) {
            return _Protractor!!
        }
        _Protractor = ImageVector.Builder(
            name = "Protractor",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 0f)
                curveTo(5.37f, 0f, 0f, 5.372f, 0f, 12f)
                reflectiveCurveToRelative(5.371f, 12f, 12f, 12f)
                curveToRelative(6.628f, 0f, 12f, -5.372f, 12f, -12f)
                reflectiveCurveTo(18.627f, 0f, 12f, 0f)
                close()
                moveToRelative(-0.273f, 3.789f)
                verticalLineToRelative(1.71f)
                horizontalLineToRelative(0.545f)
                verticalLineToRelative(-1.71f)
                arcToRelative(9.055f, 9.055f, 0f, false, true, 5.961f, 2.468f)
                lineToRelative(-1.277f, 1.278f)
                lineToRelative(0.386f, 0.386f)
                lineToRelative(1.277f, -1.278f)
                arcToRelative(9.057f, 9.057f, 0f, false, true, 2.469f, 5.96f)
                horizontalLineToRelative(-1.71f)
                verticalLineToRelative(0.546f)
                horizontalLineToRelative(1.717f)
                verticalLineToRelative(2.001f)
                horizontalLineTo(2.905f)
                verticalLineToRelative(-2f)
                horizontalLineTo(4.62f)
                verticalLineToRelative(-0.546f)
                horizontalLineToRelative(-1.71f)
                arcToRelative(9.058f, 9.058f, 0f, false, true, 2.469f, -5.96f)
                lineTo(6.658f, 7.92f)
                lineToRelative(0.386f, -0.386f)
                lineToRelative(-1.278f, -1.278f)
                arcToRelative(9.056f, 9.056f, 0f, false, true, 5.96f, -2.468f)
                close()
                moveTo(12f, 6.965f)
                arcToRelative(5.912f, 5.912f, 0f, false, false, -5.913f, 5.912f)
                horizontalLineToRelative(11.824f)
                arcTo(5.91f, 5.91f, 0f, false, false, 12f, 6.965f)
                close()
            }
        }.build()
        return _Protractor!!
    }

@Suppress("ObjectPropertyName")
private var _Protractor: ImageVector? = null
