package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.GraduationCap: ImageVector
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
            ) {
                moveTo(249.88f, 92.47f)
                lineToRelative(-120f, -64f)
                arcToRelative(4f, 4f, 0f, false, false, -3.76f, 0f)
                lineToRelative(-120f, 64f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 7.06f)
                lineTo(36f, 115.47f)
                verticalLineToRelative(50.82f)
                arcToRelative(11.92f, 11.92f, 0f, false, false, 3f, 8f)
                curveToRelative(12.65f, 14.09f, 41f, 37.73f, 89f, 37.73f)
                curveToRelative(21f, 0f, 38.2f, -4.52f, 52f, -10.79f)
                verticalLineTo(240f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(197.18f)
                arcToRelative(111.64f, 111.64f, 0f, false, false, 29f, -22.91f)
                arcToRelative(11.94f, 11.94f, 0f, false, false, 3f, -8f)
                verticalLineTo(115.47f)
                lineToRelative(29.88f, -15.94f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -7.06f)
                close()
                moveTo(128f, 204f)
                curveToRelative(-44.83f, 0f, -71.25f, -22f, -83f, -35.08f)
                arcToRelative(3.92f, 3.92f, 0f, false, true, -1f, -2.63f)
                verticalLineTo(119.73f)
                lineToRelative(82.12f, 43.8f)
                arcToRelative(4f, 4f, 0f, false, false, 3.76f, 0f)
                lineTo(180f, 136.8f)
                verticalLineToRelative(55.53f)
                curveTo(166.58f, 199f, 149.39f, 204f, 128f, 204f)
                close()
                moveToRelative(84f, -37.71f)
                arcToRelative(4f, 4f, 0f, false, true, -1f, 2.64f)
                arcToRelative(103.32f, 103.32f, 0f, false, true, -23f, 19f)
                verticalLineToRelative(-55.4f)
                lineToRelative(24f, -12.8f)
                close()
                moveToRelative(-24.59f, -42.51f)
                arcToRelative(4f, 4f, 0f, false, false, -1.53f, -1.44f)
                lineToRelative(-56f, -29.87f)
                arcToRelative(4f, 4f, 0f, false, false, -3.76f, 7.06f)
                lineTo(179.5f, 128f)
                lineTo(128f, 155.47f)
                lineTo(16.5f, 96f)
                lineTo(128f, 36.53f)
                lineTo(239.5f, 96f)
                close()
            }
        }.build()
        return _GraduationCap!!
    }

@Suppress("ObjectPropertyName")
private var _GraduationCap: ImageVector? = null
