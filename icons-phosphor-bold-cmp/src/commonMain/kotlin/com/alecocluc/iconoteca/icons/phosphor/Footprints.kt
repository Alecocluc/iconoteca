package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Footprints: ImageVector
    get() {
        if (_Footprints != null) {
            return _Footprints!!
        }
        _Footprints = ImageVector.Builder(
            name = "Footprints",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(212f, 180f)
                horizontalLineTo(156f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, 12f)
                verticalLineToRelative(12f)
                arcToRelative(40f, 40f, 0f, false, false, 80f, 0f)
                verticalLineTo(192f)
                arcTo(12f, 12f, 0f, false, false, 212f, 180f)
                close()
                moveToRelative(-28f, 40f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, -16f)
                horizontalLineToRelative(32f)
                arcTo(16f, 16f, 0f, false, true, 184f, 220f)
                close()
                moveToRelative(-84f, -64f)
                horizontalLineTo(44f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, 12f)
                verticalLineToRelative(12f)
                arcToRelative(40f, 40f, 0f, false, false, 80f, 0f)
                verticalLineTo(168f)
                arcTo(12f, 12f, 0f, false, false, 100f, 156f)
                close()
                moveTo(72f, 196f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, -16f)
                horizontalLineTo(88f)
                arcTo(16f, 16f, 0f, false, true, 72f, 196f)
                close()
                moveTo(72f, 12f)
                curveToRelative(-14.06f, 0f, -27.7f, 12.33f, -37.41f, 33.83f)
                curveToRelative(-12.45f, 27.57f, -16.78f, 67.52f, 3.14f, 90.11f)
                arcToRelative(12f, 12f, 0f, false, false, 9f, 4.06f)
                horizontalLineTo(97.25f)
                arcToRelative(12f, 12f, 0f, false, false, 9f, -4.06f)
                curveToRelative(19.92f, -22.59f, 15.59f, -62.54f, 3.14f, -90.11f)
                curveTo(99.68f, 24.33f, 86f, 12f, 72f, 12f)
                close()
                moveTo(91.07f, 116f)
                horizontalLineTo(52.9f)
                curveToRelative(-6.71f, -12.13f, -7.67f, -35.45f, 3.56f, -60.3f)
                curveTo(63.16f, 40.85f, 70.28f, 36f, 72f, 36f)
                reflectiveCurveToRelative(8.82f, 4.85f, 15.53f, 19.7f)
                curveTo(98.73f, 80.55f, 97.77f, 103.87f, 91.07f, 116f)
                close()
                moveToRelative(67.68f, 48f)
                horizontalLineToRelative(50.54f)
                arcToRelative(12f, 12f, 0f, false, false, 9f, -4.06f)
                curveToRelative(19.92f, -22.59f, 15.59f, -62.54f, 3.14f, -90.11f)
                curveTo(211.72f, 48.33f, 198.08f, 36f, 184f, 36f)
                reflectiveCurveToRelative(-27.7f, 12.33f, -37.41f, 33.83f)
                curveToRelative(-12.45f, 27.57f, -16.78f, 67.52f, 3.14f, 90.11f)
                arcTo(12f, 12f, 0f, false, false, 158.75f, 164f)
                close()
                moveToRelative(9.74f, -84.3f)
                curveTo(175.2f, 64.85f, 182.32f, 60f, 184f, 60f)
                reflectiveCurveToRelative(8.82f, 4.85f, 15.52f, 19.7f)
                curveToRelative(11.23f, 24.85f, 10.27f, 48.17f, 3.56f, 60.3f)
                horizontalLineTo(164.93f)
                curveTo(158.23f, 127.87f, 157.27f, 104.55f, 168.49f, 79.7f)
                close()
            }
        }.build()
        return _Footprints!!
    }

@Suppress("ObjectPropertyName")
private var _Footprints: ImageVector? = null
