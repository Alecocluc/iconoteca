package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.GraduationCap: ImageVector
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
                moveTo(250.82f, 90.71f)
                lineToRelative(-120f, -64f)
                arcToRelative(5.94f, 5.94f, 0f, false, false, -5.64f, 0f)
                lineToRelative(-120f, 64f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 10.58f)
                lineTo(34f, 116.67f)
                verticalLineToRelative(49.62f)
                arcToRelative(14f, 14f, 0f, false, false, 3.55f, 9.32f)
                curveTo(50.42f, 189.94f, 79.29f, 214f, 128f, 214f)
                arcToRelative(127.21f, 127.21f, 0f, false, false, 50f, -9.73f)
                verticalLineTo(240f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(198.35f)
                arcToRelative(113.18f, 113.18f, 0f, false, false, 28.45f, -22.75f)
                arcToRelative(13.91f, 13.91f, 0f, false, false, 3.55f, -9.31f)
                verticalLineTo(116.67f)
                lineToRelative(28.82f, -15.38f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -10.58f)
                close()
                moveTo(128f, 202f)
                curveToRelative(-44f, 0f, -70f, -21.56f, -81.52f, -34.41f)
                arcToRelative(2f, 2f, 0f, false, true, -0.48f, -1.3f)
                verticalLineTo(123.07f)
                lineToRelative(79.18f, 42.22f)
                arcToRelative(6f, 6f, 0f, false, false, 5.64f, 0f)
                lineTo(178f, 140.13f)
                verticalLineToRelative(51f)
                curveTo(165f, 197.35f, 148.45f, 202f, 128f, 202f)
                close()
                moveToRelative(82f, -35.71f)
                arcToRelative(2f, 2f, 0f, false, true, -0.48f, 1.3f)
                arcTo(100.25f, 100.25f, 0f, false, true, 190f, 184.3f)
                verticalLineTo(133.73f)
                lineToRelative(20f, -10.66f)
                close()
                moveToRelative(-22.15f, -45f)
                arcToRelative(6.27f, 6.27f, 0f, false, false, -1f, -0.71f)
                lineToRelative(-56f, -29.86f)
                arcToRelative(6f, 6f, 0f, false, false, -5.64f, 10.58f)
                lineTo(175.25f, 128f)
                lineTo(128f, 153.2f)
                lineTo(20.75f, 96f)
                lineTo(128f, 38.8f)
                lineTo(235.25f, 96f)
                close()
            }
        }.build()
        return _GraduationCap!!
    }

@Suppress("ObjectPropertyName")
private var _GraduationCap: ImageVector? = null
