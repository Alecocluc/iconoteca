package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.SwimmingPool: ImageVector
    get() {
        if (_SwimmingPool != null) {
            return _SwimmingPool!!
        }
        _SwimmingPool = ImageVector.Builder(
            name = "SwimmingPool",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(224f, 168f)
                verticalLineToRelative(40f)
                curveToRelative(-24f, 0f, -24f, 16f, -48f, 16f)
                reflectiveCurveToRelative(-24f, -16f, -48f, -16f)
                reflectiveCurveToRelative(-24f, 16f, -48f, 16f)
                reflectiveCurveToRelative(-24f, -16f, -48f, -16f)
                verticalLineTo(168f)
                curveToRelative(24f, 0f, 24f, 16f, 48f, 16f)
                reflectiveCurveToRelative(24f, -16f, 48f, -16f)
                reflectiveCurveToRelative(24f, 16f, 48f, 16f)
                reflectiveCurveTo(200f, 168f, 224f, 168f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(88f, 149.39f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                verticalLineTo(128f)
                horizontalLineToRelative(64f)
                verticalLineToRelative(15.29f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(32f)
                arcToRelative(8f, 8f, 0f, false, false, -16f, 0f)
                verticalLineTo(48f)
                horizontalLineTo(96f)
                verticalLineTo(32f)
                arcToRelative(8f, 8f, 0f, false, false, -16f, 0f)
                verticalLineTo(141.39f)
                arcTo(8f, 8f, 0f, false, false, 88f, 149.39f)
                close()
                moveTo(96f, 112f)
                verticalLineTo(96f)
                horizontalLineToRelative(64f)
                verticalLineToRelative(16f)
                close()
                moveToRelative(64f, -48f)
                verticalLineTo(80f)
                horizontalLineTo(96f)
                verticalLineTo(64f)
                close()
                moveTo(24f, 168f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                curveToRelative(14.42f, 0f, 22.19f, 5.18f, 28.44f, 9.34f)
                curveTo(66f, 173.06f, 70.42f, 176f, 80f, 176f)
                reflectiveCurveToRelative(14f, -2.94f, 19.56f, -6.66f)
                curveToRelative(6.24f, -4.16f, 14f, -9.34f, 28.43f, -9.34f)
                reflectiveCurveToRelative(22.2f, 5.18f, 28.44f, 9.34f)
                curveToRelative(5.58f, 3.72f, 10f, 6.66f, 19.57f, 6.66f)
                reflectiveCurveToRelative(14f, -2.94f, 19.56f, -6.66f)
                curveToRelative(6.25f, -4.16f, 14f, -9.34f, 28.44f, -9.34f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                curveToRelative(-9.58f, 0f, -14f, 2.94f, -19.56f, 6.66f)
                curveToRelative(-6.25f, 4.16f, -14f, 9.34f, -28.44f, 9.34f)
                reflectiveCurveToRelative(-22.2f, -5.18f, -28.44f, -9.34f)
                curveTo(142f, 178.94f, 137.57f, 176f, 128f, 176f)
                reflectiveCurveToRelative(-14f, 2.94f, -19.56f, 6.66f)
                curveToRelative(-6.24f, 4.16f, -14f, 9.34f, -28.43f, 9.34f)
                reflectiveCurveToRelative(-22.19f, -5.18f, -28.44f, -9.34f)
                curveTo(46f, 178.94f, 41.58f, 176f, 32f, 176f)
                arcTo(8f, 8f, 0f, false, true, 24f, 168f)
                close()
                moveToRelative(208f, 40f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                curveToRelative(-9.58f, 0f, -14f, 2.94f, -19.56f, 6.66f)
                curveToRelative(-6.25f, 4.16f, -14f, 9.34f, -28.44f, 9.34f)
                reflectiveCurveToRelative(-22.2f, -5.18f, -28.44f, -9.34f)
                curveTo(142f, 218.94f, 137.57f, 216f, 128f, 216f)
                reflectiveCurveToRelative(-14f, 2.94f, -19.56f, 6.66f)
                curveToRelative(-6.24f, 4.16f, -14f, 9.34f, -28.43f, 9.34f)
                reflectiveCurveToRelative(-22.19f, -5.18f, -28.44f, -9.34f)
                curveTo(46f, 218.94f, 41.58f, 216f, 32f, 216f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                curveToRelative(14.42f, 0f, 22.19f, 5.18f, 28.44f, 9.34f)
                curveTo(66f, 213.06f, 70.42f, 216f, 80f, 216f)
                reflectiveCurveToRelative(14f, -2.94f, 19.56f, -6.66f)
                curveToRelative(6.24f, -4.16f, 14f, -9.34f, 28.43f, -9.34f)
                reflectiveCurveToRelative(22.2f, 5.18f, 28.44f, 9.34f)
                curveToRelative(5.58f, 3.72f, 10f, 6.66f, 19.57f, 6.66f)
                reflectiveCurveToRelative(14f, -2.94f, 19.56f, -6.66f)
                curveToRelative(6.25f, -4.16f, 14f, -9.34f, 28.44f, -9.34f)
                arcTo(8f, 8f, 0f, false, true, 232f, 208f)
                close()
            }
        }.build()
        return _SwimmingPool!!
    }

@Suppress("ObjectPropertyName")
private var _SwimmingPool: ImageVector? = null
