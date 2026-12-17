package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Database: ImageVector
    get() {
        if (_Database != null) {
            return _Database!!
        }
        _Database = ImageVector.Builder(
            name = "Database",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 26f)
                curveTo(75.29f, 26f, 34f, 49.72f, 34f, 80f)
                verticalLineToRelative(96f)
                curveToRelative(0f, 30.28f, 41.29f, 54f, 94f, 54f)
                reflectiveCurveToRelative(94f, -23.72f, 94f, -54f)
                verticalLineTo(80f)
                curveTo(222f, 49.72f, 180.71f, 26f, 128f, 26f)
                close()
                moveToRelative(0f, 12f)
                curveToRelative(44.45f, 0f, 82f, 19.23f, 82f, 42f)
                reflectiveCurveToRelative(-37.55f, 42f, -82f, 42f)
                reflectiveCurveTo(46f, 102.77f, 46f, 80f)
                reflectiveCurveTo(83.55f, 38f, 128f, 38f)
                close()
                moveToRelative(82f, 138f)
                curveToRelative(0f, 22.77f, -37.55f, 42f, -82f, 42f)
                reflectiveCurveToRelative(-82f, -19.23f, -82f, -42f)
                verticalLineTo(154.79f)
                curveTo(62f, 171.16f, 92.37f, 182f, 128f, 182f)
                reflectiveCurveToRelative(66f, -10.84f, 82f, -27.21f)
                close()
                moveToRelative(0f, -48f)
                curveToRelative(0f, 22.77f, -37.55f, 42f, -82f, 42f)
                reflectiveCurveToRelative(-82f, -19.23f, -82f, -42f)
                verticalLineTo(106.79f)
                curveTo(62f, 123.16f, 92.37f, 134f, 128f, 134f)
                reflectiveCurveToRelative(66f, -10.84f, 82f, -27.21f)
                close()
            }
        }.build()
        return _Database!!
    }

@Suppress("ObjectPropertyName")
private var _Database: ImageVector? = null
