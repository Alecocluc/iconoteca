package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.GraduationCap: ImageVector
    get() {
        if (_GraduationCap != null) {
            return _GraduationCap!!
        }
        _GraduationCap = ImageVector.Builder(
            name = "GraduationCap",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(216f, 113.07f)
                verticalLineToRelative(53.22f)
                arcToRelative(8f, 8f, 0f, false, true, -2f, 5.31f)
                curveToRelative(-11.3f, 12.59f, -38.9f, 36.4f, -86f, 36.4f)
                reflectiveCurveToRelative(-74.68f, -23.81f, -86f, -36.4f)
                arcToRelative(8f, 8f, 0f, false, true, -2f, -5.31f)
                verticalLineTo(113.07f)
                lineTo(128f, 160f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(251.76f, 88.94f)
                lineToRelative(-120f, -64f)
                arcToRelative(8f, 8f, 0f, false, false, -7.52f, 0f)
                lineToRelative(-120f, 64f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 14.12f)
                lineTo(32f, 117.87f)
                verticalLineToRelative(48.42f)
                arcToRelative(15.91f, 15.91f, 0f, false, false, 4.06f, 10.65f)
                curveTo(49.16f, 191.53f, 78.51f, 216f, 128f, 216f)
                arcToRelative(130f, 130f, 0f, false, false, 48f, -8.76f)
                verticalLineTo(240f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(199.51f)
                arcToRelative(115.63f, 115.63f, 0f, false, false, 27.94f, -22.57f)
                arcTo(15.91f, 15.91f, 0f, false, false, 224f, 166.29f)
                verticalLineTo(117.87f)
                lineToRelative(27.76f, -14.81f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -14.12f)
                close()
                moveTo(128f, 200f)
                curveToRelative(-43.27f, 0f, -68.72f, -21.14f, -80f, -33.71f)
                verticalLineTo(126.4f)
                lineToRelative(76.24f, 40.66f)
                arcToRelative(8f, 8f, 0f, false, false, 7.52f, 0f)
                lineTo(176f, 143.47f)
                verticalLineToRelative(46.34f)
                curveTo(163.4f, 195.69f, 147.52f, 200f, 128f, 200f)
                close()
                moveToRelative(80f, -33.75f)
                arcToRelative(97.83f, 97.83f, 0f, false, true, -16f, 14.25f)
                verticalLineTo(134.93f)
                lineToRelative(16f, -8.53f)
                close()
                moveTo(188f, 118.94f)
                lineToRelative(-0.22f, -0.13f)
                lineToRelative(-56f, -29.87f)
                arcToRelative(8f, 8f, 0f, false, false, -7.52f, 14.12f)
                lineTo(171f, 128f)
                lineToRelative(-43f, 22.93f)
                lineTo(25f, 96f)
                lineTo(128f, 41.07f)
                lineTo(231f, 96f)
                close()
            }
        }.build()
        return _GraduationCap!!
    }

@Suppress("ObjectPropertyName")
private var _GraduationCap: ImageVector? = null
