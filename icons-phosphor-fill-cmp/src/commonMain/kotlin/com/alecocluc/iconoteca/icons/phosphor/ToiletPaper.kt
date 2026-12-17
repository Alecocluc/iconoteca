package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.ToiletPaper: ImageVector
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
                moveTo(184f, 120f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(160f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineToRelative(16f)
                arcTo(8f, 8f, 0f, false, true, 184f, 120f)
                close()
                moveToRelative(56f, 0f)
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
                moveTo(76f, 120f)
                arcToRelative(12f, 12f, 0f, true, false, -12f, 12f)
                arcTo(12f, 12f, 0f, false, false, 76f, 120f)
                close()
                moveToRelative(148f, 8f)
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
                horizontalLineTo(224f)
                close()
            }
        }.build()
        return _ToiletPaper!!
    }

@Suppress("ObjectPropertyName")
private var _ToiletPaper: ImageVector? = null
