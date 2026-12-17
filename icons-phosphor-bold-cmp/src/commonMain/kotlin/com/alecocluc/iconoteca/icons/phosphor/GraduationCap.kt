package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.GraduationCap: ImageVector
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
                moveTo(249.8f, 85.49f)
                lineToRelative(-116f, -64f)
                arcToRelative(12f, 12f, 0f, false, false, -11.6f, 0f)
                lineToRelative(-116f, 64f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 21f)
                lineToRelative(21.8f, 12f)
                verticalLineToRelative(47.76f)
                arcToRelative(19.89f, 19.89f, 0f, false, false, 5.09f, 13.32f)
                curveTo(46.63f, 194.7f, 77f, 220f, 128f, 220f)
                arcToRelative(136.88f, 136.88f, 0f, false, false, 40f, -5.75f)
                verticalLineTo(240f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineTo(204.12f)
                arcToRelative(119.53f, 119.53f, 0f, false, false, 30.91f, -24.51f)
                arcTo(19.89f, 19.89f, 0f, false, false, 228f, 166.29f)
                verticalLineTo(118.53f)
                lineToRelative(21.8f, -12f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -21f)
                close()
                moveTo(128f, 45.71f)
                lineTo(219.16f, 96f)
                lineTo(186f, 114.3f)
                arcToRelative(1.88f, 1.88f, 0f, false, true, -0.18f, -0.12f)
                lineToRelative(-52f, -28.69f)
                arcToRelative(12f, 12f, 0f, false, false, -11.6f, 21f)
                lineToRelative(39f, 21.49f)
                lineTo(128f, 146.3f)
                lineTo(36.84f, 96f)
                close()
                moveTo(128f, 196f)
                curveToRelative(-40.42f, 0f, -64.65f, -19.07f, -76f, -31.27f)
                verticalLineToRelative(-33f)
                lineToRelative(70.2f, 38.74f)
                arcToRelative(12f, 12f, 0f, false, false, 11.6f, 0f)
                lineTo(168f, 151.64f)
                verticalLineToRelative(37.23f)
                arcTo(110.46f, 110.46f, 0f, false, true, 128f, 196f)
                close()
                moveToRelative(76f, -31.27f)
                arcToRelative(93.21f, 93.21f, 0f, false, true, -12f, 10.81f)
                verticalLineTo(138.39f)
                lineToRelative(12f, -6.62f)
                close()
            }
        }.build()
        return _GraduationCap!!
    }

@Suppress("ObjectPropertyName")
private var _GraduationCap: ImageVector? = null
