package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.CompassTool: ImageVector
    get() {
        if (_CompassTool != null) {
            return _CompassTool!!
        }
        _CompassTool = ImageVector.Builder(
            name = "CompassTool",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(218.68f, 125.46f)
                arcToRelative(12f, 12f, 0f, true, false, -21.37f, -10.92f)
                arcToRelative(75.15f, 75.15f, 0f, false, true, -27.66f, 29.64f)
                lineToRelative(-13.5f, -30.39f)
                arcTo(44f, 44f, 0f, false, false, 140f, 37.68f)
                verticalLineTo(24f)
                arcToRelative(12f, 12f, 0f, false, false, -24f, 0f)
                verticalLineTo(37.68f)
                arcToRelative(44f, 44f, 0f, false, false, -16.15f, 76.11f)
                lineTo(53f, 219.12f)
                arcTo(12f, 12f, 0f, false, false, 59.13f, 235f)
                arcTo(11.86f, 11.86f, 0f, false, false, 64f, 236f)
                arcToRelative(12f, 12f, 0f, false, false, 11f, -7.13f)
                lineToRelative(23.67f, -53.26f)
                arcTo(99.52f, 99.52f, 0f, false, false, 128f, 180f)
                arcToRelative(102.81f, 102.81f, 0f, false, false, 29.39f, -4.32f)
                lineTo(181f, 228.87f)
                arcTo(12f, 12f, 0f, false, false, 192f, 236f)
                arcToRelative(11.85f, 11.85f, 0f, false, false, 4.86f, -1f)
                arcTo(12f, 12f, 0f, false, false, 203f, 219.12f)
                lineToRelative(-23.51f, -52.9f)
                arcTo(99.39f, 99.39f, 0f, false, false, 218.68f, 125.46f)
                close()
                moveTo(128f, 60f)
                arcToRelative(20f, 20f, 0f, true, true, -20f, 20f)
                arcTo(20f, 20f, 0f, false, true, 128f, 60f)
                close()
                moveToRelative(0f, 96f)
                arcToRelative(75.8f, 75.8f, 0f, false, true, -19.52f, -2.53f)
                lineToRelative(13.3f, -29.92f)
                arcToRelative(43.21f, 43.21f, 0f, false, false, 12.44f, 0f)
                lineToRelative(13.33f, 30f)
                arcTo(79.11f, 79.11f, 0f, false, true, 128f, 156f)
                close()
            }
        }.build()
        return _CompassTool!!
    }

@Suppress("ObjectPropertyName")
private var _CompassTool: ImageVector? = null
