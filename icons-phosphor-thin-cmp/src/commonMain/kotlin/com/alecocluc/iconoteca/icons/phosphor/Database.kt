package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Database: ImageVector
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
                moveTo(192.14f, 42.55f)
                curveTo(174.94f, 33.17f, 152.16f, 28f, 128f, 28f)
                reflectiveCurveTo(81.06f, 33.17f, 63.86f, 42.55f)
                curveTo(45.89f, 52.35f, 36f, 65.65f, 36f, 80f)
                verticalLineToRelative(96f)
                curveToRelative(0f, 14.35f, 9.89f, 27.65f, 27.86f, 37.45f)
                curveToRelative(17.2f, 9.38f, 40f, 14.55f, 64.14f, 14.55f)
                reflectiveCurveToRelative(46.94f, -5.17f, 64.14f, -14.55f)
                curveToRelative(18f, -9.8f, 27.86f, -23.1f, 27.86f, -37.45f)
                verticalLineTo(80f)
                curveTo(220f, 65.65f, 210.11f, 52.35f, 192.14f, 42.55f)
                close()
                moveTo(212f, 176f)
                curveToRelative(0f, 11.29f, -8.41f, 22.1f, -23.69f, 30.43f)
                curveTo(172.27f, 215.18f, 150.85f, 220f, 128f, 220f)
                reflectiveCurveToRelative(-44.27f, -4.82f, -60.31f, -13.57f)
                curveTo(52.41f, 198.1f, 44f, 187.29f, 44f, 176f)
                verticalLineTo(149.48f)
                curveToRelative(4.69f, 5.93f, 11.37f, 11.34f, 19.86f, 16f)
                curveToRelative(17.2f, 9.38f, 40f, 14.55f, 64.14f, 14.55f)
                reflectiveCurveToRelative(46.94f, -5.17f, 64.14f, -14.55f)
                curveToRelative(8.49f, -4.63f, 15.17f, -10f, 19.86f, -16f)
                close()
                moveToRelative(0f, -48f)
                curveToRelative(0f, 11.29f, -8.41f, 22.1f, -23.69f, 30.43f)
                curveTo(172.27f, 167.18f, 150.85f, 172f, 128f, 172f)
                reflectiveCurveToRelative(-44.27f, -4.82f, -60.31f, -13.57f)
                curveTo(52.41f, 150.1f, 44f, 139.29f, 44f, 128f)
                verticalLineTo(101.48f)
                curveToRelative(4.69f, 5.93f, 11.37f, 11.34f, 19.86f, 16f)
                curveToRelative(17.2f, 9.38f, 40f, 14.55f, 64.14f, 14.55f)
                reflectiveCurveToRelative(46.94f, -5.17f, 64.14f, -14.55f)
                curveToRelative(8.49f, -4.63f, 15.17f, -10f, 19.86f, -16f)
                close()
                moveToRelative(-23.69f, -17.57f)
                curveTo(172.27f, 119.18f, 150.85f, 124f, 128f, 124f)
                reflectiveCurveToRelative(-44.27f, -4.82f, -60.31f, -13.57f)
                curveTo(52.41f, 102.1f, 44f, 91.29f, 44f, 80f)
                reflectiveCurveToRelative(8.41f, -22.1f, 23.69f, -30.43f)
                curveTo(83.73f, 40.82f, 105.15f, 36f, 128f, 36f)
                reflectiveCurveToRelative(44.27f, 4.82f, 60.31f, 13.57f)
                curveTo(203.59f, 57.9f, 212f, 68.71f, 212f, 80f)
                reflectiveCurveTo(203.59f, 102.1f, 188.31f, 110.43f)
                close()
            }
        }.build()
        return _Database!!
    }

@Suppress("ObjectPropertyName")
private var _Database: ImageVector? = null
