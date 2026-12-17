package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Student: ImageVector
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
                moveTo(227.79f, 52.62f)
                lineToRelative(-96f, -32f)
                arcToRelative(11.85f, 11.85f, 0f, false, false, -7.58f, 0f)
                lineToRelative(-96f, 32f)
                arcTo(12f, 12f, 0f, false, false, 20f, 63.37f)
                arcTo(6.05f, 6.05f, 0f, false, false, 20f, 64f)
                verticalLineToRelative(80f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineTo(80.65f)
                lineToRelative(23.71f, 7.9f)
                arcToRelative(67.92f, 67.92f, 0f, false, false, 18.42f, 85f)
                arcTo(100.36f, 100.36f, 0f, false, false, 46f, 209.44f)
                arcToRelative(12f, 12f, 0f, true, false, 20.1f, 13.11f)
                curveTo(80.37f, 200.59f, 103f, 188f, 128f, 188f)
                reflectiveCurveToRelative(47.63f, 12.59f, 61.95f, 34.55f)
                arcToRelative(12f, 12f, 0f, true, false, 20.1f, -13.11f)
                arcToRelative(100.36f, 100.36f, 0f, false, false, -40.18f, -35.92f)
                arcToRelative(67.92f, 67.92f, 0f, false, false, 18.42f, -85f)
                lineToRelative(39.5f, -13.17f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -22.76f)
                close()
                moveToRelative(-99.79f, -8f)
                lineTo(186.05f, 64f)
                lineTo(128f, 83.35f)
                lineTo(70f, 64f)
                close()
                moveTo(172f, 120f)
                arcTo(44f, 44f, 0f, true, true, 90.94f, 96.29f)
                lineToRelative(33.27f, 11.09f)
                arcToRelative(11.89f, 11.89f, 0f, false, false, 7.58f, 0f)
                lineToRelative(33.27f, -11.09f)
                arcTo(43.85f, 43.85f, 0f, false, true, 172f, 120f)
                close()
            }
        }.build()
        return _Student!!
    }

@Suppress("ObjectPropertyName")
private var _Student: ImageVector? = null
