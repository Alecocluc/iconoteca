package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.StarHalf: ImageVector
    get() {
        if (_StarHalf != null) {
            return _StarHalf!!
        }
        _StarHalf = ImageVector.Builder(
            name = "StarHalf",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(239.2f, 97.29f)
                arcToRelative(16f, 16f, 0f, false, false, -13.81f, -11f)
                lineTo(166f, 81.17f)
                lineTo(142.72f, 25.81f)
                arcToRelative(15.95f, 15.95f, 0f, false, false, -29.44f, 0f)
                lineTo(90.07f, 81.17f)
                lineTo(30.61f, 86.31f)
                arcToRelative(16f, 16f, 0f, false, false, -9.11f, 28.07f)
                lineTo(66.61f, 153.8f)
                lineTo(53.09f, 212.34f)
                arcToRelative(16f, 16f, 0f, false, false, 23.84f, 17.34f)
                lineToRelative(51f, -31f)
                lineToRelative(51.11f, 31f)
                arcToRelative(16f, 16f, 0f, false, false, 23.84f, -17.34f)
                lineToRelative(-13.51f, -58.6f)
                lineToRelative(45.1f, -39.36f)
                arcTo(16f, 16f, 0f, false, false, 239.2f, 97.29f)
                close()
                moveToRelative(-15.22f, 5f)
                lineToRelative(-45.1f, 39.36f)
                arcToRelative(16f, 16f, 0f, false, false, -5.08f, 15.71f)
                lineTo(187.35f, 216f)
                verticalLineToRelative(0f)
                lineToRelative(-51.07f, -31f)
                arcToRelative(15.9f, 15.9f, 0f, false, false, -8.27f, -2.32f)
                verticalLineTo(32.09f)
                horizontalLineToRelative(0f)
                lineToRelative(23.2f, 55.28f)
                arcToRelative(16f, 16f, 0f, false, false, 13.35f, 9.75f)
                lineTo(224f, 102.26f)
                reflectiveCurveTo(224f, 102.32f, 224f, 102.33f)
                close()
            }
        }.build()
        return _StarHalf!!
    }

@Suppress("ObjectPropertyName")
private var _StarHalf: ImageVector? = null
