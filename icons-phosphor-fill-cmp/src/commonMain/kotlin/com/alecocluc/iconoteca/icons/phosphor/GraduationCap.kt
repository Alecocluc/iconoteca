package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.GraduationCap: ImageVector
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
                moveTo(176f, 207.24f)
                arcToRelative(119f, 119f, 0f, false, false, 16f, -7.73f)
                verticalLineTo(240f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                close()
                moveToRelative(11.76f, -88.43f)
                lineToRelative(-56f, -29.87f)
                arcToRelative(8f, 8f, 0f, false, false, -7.52f, 14.12f)
                lineTo(171f, 128f)
                lineToRelative(17f, -9.06f)
                close()
                moveToRelative(64f, -29.87f)
                lineToRelative(-120f, -64f)
                arcToRelative(8f, 8f, 0f, false, false, -7.52f, 0f)
                lineToRelative(-120f, 64f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 14.12f)
                lineTo(32f, 117.87f)
                verticalLineToRelative(48.42f)
                arcToRelative(15.91f, 15.91f, 0f, false, false, 4.06f, 10.65f)
                curveTo(49.16f, 191.53f, 78.51f, 216f, 128f, 216f)
                arcToRelative(130f, 130f, 0f, false, false, 48f, -8.76f)
                verticalLineTo(130.67f)
                lineTo(171f, 128f)
                lineToRelative(-43f, 22.93f)
                lineTo(43.83f, 106f)
                lineToRelative(0f, 0f)
                lineTo(25f, 96f)
                lineTo(128f, 41.07f)
                lineTo(231f, 96f)
                lineToRelative(-18.78f, 10f)
                lineToRelative(-0.06f, 0f)
                lineTo(188f, 118.94f)
                arcToRelative(8f, 8f, 0f, false, true, 4f, 6.93f)
                verticalLineToRelative(73.64f)
                arcToRelative(115.63f, 115.63f, 0f, false, false, 27.94f, -22.57f)
                arcTo(15.91f, 15.91f, 0f, false, false, 224f, 166.29f)
                verticalLineTo(117.87f)
                lineToRelative(27.76f, -14.81f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -14.12f)
                close()
            }
        }.build()
        return _GraduationCap!!
    }

@Suppress("ObjectPropertyName")
private var _GraduationCap: ImageVector? = null
