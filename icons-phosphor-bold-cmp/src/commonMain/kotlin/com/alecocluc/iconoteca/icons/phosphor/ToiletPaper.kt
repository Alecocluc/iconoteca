package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.ToiletPaper: ImageVector
    get() {
        if (_ToiletPaper != null) {
            return _ToiletPaper!!
        }
        _ToiletPaper = ImageVector.Builder(
            name = "ToiletPaper",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 120f)
                arcToRelative(16f, 16f, 0f, true, true, -16f, -16f)
                arcTo(16f, 16f, 0f, false, true, 80f, 120f)
                close()
                moveToRelative(164f, 0f)
                verticalLineToRelative(88f)
                arcToRelative(20f, 20f, 0f, false, true, -20f, 20f)
                horizontalLineTo(112f)
                arcToRelative(20f, 20f, 0f, false, true, -20f, -20f)
                verticalLineToRelative(-9.61f)
                curveTo(84f, 207.07f, 74.46f, 212f, 64f, 212f)
                curveToRelative(-29.65f, 0f, -52f, -39.55f, -52f, -92f)
                reflectiveCurveTo(34.35f, 28f, 64f, 28f)
                horizontalLineTo(192f)
                curveTo(221.65f, 28f, 244f, 67.55f, 244f, 120f)
                close()
                moveTo(92f, 120f)
                curveToRelative(0f, -19.26f, -3.81f, -37.92f, -10.45f, -51.2f)
                curveTo(76.29f, 58.28f, 69.73f, 52f, 64f, 52f)
                reflectiveCurveTo(51.71f, 58.28f, 46.45f, 68.8f)
                curveTo(39.81f, 82.08f, 36f, 100.74f, 36f, 120f)
                reflectiveCurveToRelative(3.81f, 37.92f, 10.45f, 51.2f)
                curveTo(51.71f, 181.72f, 58.27f, 188f, 64f, 188f)
                reflectiveCurveToRelative(12.29f, -6.28f, 17.55f, -16.8f)
                curveTo(88.19f, 157.92f, 92f, 139.26f, 92f, 120f)
                close()
                moveToRelative(128f, 84f)
                verticalLineTo(132f)
                horizontalLineToRelative(-8f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -24f)
                horizontalLineToRelative(7.5f)
                curveToRelative(-1.23f, -14.85f, -4.7f, -28.71f, -9.95f, -39.2f)
                reflectiveCurveTo(197.73f, 52f, 192f, 52f)
                horizontalLineTo(99.74f)
                curveToRelative(8.61f, 14.11f, 14.35f, 33.56f, 15.86f, 56f)
                horizontalLineTo(124f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, 24f)
                horizontalLineToRelative(-8f)
                verticalLineToRelative(72f)
                close()
                moveToRelative(-48f, -96f)
                horizontalLineToRelative(-8f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineToRelative(8f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                close()
            }
        }.build()
        return _ToiletPaper!!
    }

@Suppress("ObjectPropertyName")
private var _ToiletPaper: ImageVector? = null
