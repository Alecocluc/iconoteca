package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Duckdb: ImageVector
    get() {
        if (_Duckdb != null) {
            return _Duckdb!!
        }
        _Duckdb = ImageVector.Builder(
            name = "Duckdb",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 0f)
                curveTo(5.363f, 0f, 0f, 5.363f, 0f, 12f)
                reflectiveCurveToRelative(5.363f, 12f, 12f, 12f)
                reflectiveCurveToRelative(12f, -5.363f, 12f, -12f)
                reflectiveCurveTo(18.637f, 0f, 12f, 0f)
                close()
                moveTo(9.502f, 7.03f)
                arcToRelative(4.974f, 4.974f, 0f, false, true, 4.97f, 4.97f)
                arcToRelative(4.974f, 4.974f, 0f, false, true, -4.97f, 4.97f)
                arcTo(4.974f, 4.974f, 0f, false, true, 4.532f, 12f)
                arcToRelative(4.974f, 4.974f, 0f, false, true, 4.97f, -4.97f)
                close()
                moveToRelative(6.563f, 3.183f)
                horizontalLineToRelative(2.351f)
                curveToRelative(0.98f, 0f, 1.787f, 0.782f, 1.787f, 1.762f)
                reflectiveCurveToRelative(-0.807f, 1.789f, -1.787f, 1.789f)
                horizontalLineToRelative(-2.351f)
                verticalLineToRelative(-3.551f)
                close()
            }
        }.build()
        return _Duckdb!!
    }

@Suppress("ObjectPropertyName")
private var _Duckdb: ImageVector? = null
