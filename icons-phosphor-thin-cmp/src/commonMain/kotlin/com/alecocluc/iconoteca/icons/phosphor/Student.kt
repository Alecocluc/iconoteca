package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Student: ImageVector
    get() {
        if (_Student != null) {
            return _Student!!
        }
        _Student = ImageVector.Builder(
            name = "Student",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(225.27f, 60.21f)
                lineToRelative(-96f, -32f)
                arcToRelative(4f, 4f, 0f, false, false, -2.54f, 0f)
                lineToRelative(-96f, 32f)
                arcTo(4f, 4f, 0f, false, false, 28f, 64f)
                verticalLineToRelative(80f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(69.55f)
                lineTo(79.88f, 84.18f)
                arcToRelative(60f, 60f, 0f, false, false, 24.54f, 91f)
                curveToRelative(-20.86f, 5.74f, -39f, 19.13f, -51.77f, 38.65f)
                arcToRelative(4f, 4f, 0f, false, false, 6.7f, 4.36f)
                curveTo(75.17f, 193.92f, 100.2f, 180f, 128f, 180f)
                reflectiveCurveToRelative(52.83f, 13.92f, 68.65f, 38.18f)
                arcToRelative(4f, 4f, 0f, false, false, 6.7f, -4.36f)
                curveToRelative(-12.72f, -19.52f, -30.91f, -32.91f, -51.77f, -38.65f)
                arcToRelative(60f, 60f, 0f, false, false, 24.54f, -91f)
                lineToRelative(49.15f, -16.39f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -7.58f)
                close()
                moveTo(180f, 120f)
                arcTo(52f, 52f, 0f, true, true, 87.93f, 86.86f)
                lineToRelative(38.8f, 12.93f)
                arcToRelative(3.95f, 3.95f, 0f, false, false, 2.54f, 0f)
                lineToRelative(38.8f, -12.93f)
                arcTo(51.85f, 51.85f, 0f, false, true, 180f, 120f)
                close()
                moveTo(128f, 91.78f)
                lineTo(44.65f, 64f)
                lineTo(128f, 36.22f)
                lineTo(211.35f, 64f)
                close()
            }
        }.build()
        return _Student!!
    }

@Suppress("ObjectPropertyName")
private var _Student: ImageVector? = null
