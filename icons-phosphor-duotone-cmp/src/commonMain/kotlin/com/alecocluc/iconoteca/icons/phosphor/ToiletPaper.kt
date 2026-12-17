package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.ToiletPaper: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(104f, 120f)
                curveToRelative(0f, 44.18f, -17.91f, 80f, -40f, 80f)
                reflectiveCurveToRelative(-40f, -35.82f, -40f, -80f)
                reflectiveCurveTo(41.91f, 40f, 64f, 40f)
                reflectiveCurveTo(104f, 75.82f, 104f, 120f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(76f, 120f)
                arcToRelative(12f, 12f, 0f, true, true, -12f, -12f)
                arcTo(12f, 12f, 0f, false, true, 76f, 120f)
                close()
                moveToRelative(164f, 0f)
                verticalLineToRelative(88f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, 16f)
                horizontalLineTo(112f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, -16f)
                verticalLineTo(186.35f)
                curveTo(87.37f, 200.37f, 76.18f, 208f, 64f, 208f)
                curveToRelative(-13.87f, 0f, -26.46f, -9.89f, -35.44f, -27.85f)
                curveTo(20.46f, 164f, 16f, 142.59f, 16f, 120f)
                reflectiveCurveToRelative(4.46f, -43.95f, 12.56f, -60.15f)
                curveTo(37.54f, 41.89f, 50.13f, 32f, 64f, 32f)
                horizontalLineTo(192f)
                curveToRelative(13.87f, 0f, 26.46f, 9.89f, 35.44f, 27.85f)
                curveTo(235.54f, 76.05f, 240f, 97.41f, 240f, 120f)
                close()
                moveTo(96f, 120f)
                curveToRelative(0f, -42.43f, -16.86f, -72f, -32f, -72f)
                reflectiveCurveTo(32f, 77.57f, 32f, 120f)
                reflectiveCurveToRelative(16.86f, 72f, 32f, 72f)
                reflectiveCurveTo(96f, 162.43f, 96f, 120f)
                close()
                moveToRelative(128f, 88f)
                verticalLineTo(128f)
                horizontalLineTo(208f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineToRelative(15.79f)
                curveTo(221.84f, 73.9f, 206.16f, 48f, 192f, 48f)
                horizontalLineTo(92.12f)
                arcToRelative(73.6f, 73.6f, 0f, false, true, 7.32f, 11.85f)
                curveToRelative(7.14f, 14.28f, 11.44f, 32.56f, 12.37f, 52.15f)
                horizontalLineTo(128f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                horizontalLineTo(112f)
                verticalLineToRelative(80f)
                close()
                moveToRelative(-48f, -96f)
                horizontalLineTo(160f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineToRelative(16f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                close()
            }
        }.build()
        return _ToiletPaper!!
    }

@Suppress("ObjectPropertyName")
private var _ToiletPaper: ImageVector? = null
