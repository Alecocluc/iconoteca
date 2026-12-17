package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.LineSegments: ImageVector
    get() {
        if (_LineSegments != null) {
            return _LineSegments!!
        }
        _LineSegments = ImageVector.Builder(
            name = "LineSegments",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(241.47f, 30.53f)
                arcToRelative(36f, 36f, 0f, false, false, -50.92f, 0f)
                horizontalLineToRelative(0f)
                arcToRelative(36.06f, 36.06f, 0f, false, false, -1.2f, 49.66f)
                lineToRelative(-23.83f, 44.26f)
                arcToRelative(36.08f, 36.08f, 0f, false, false, -21f, 3.07f)
                lineToRelative(-16f, -16f)
                arcToRelative(36f, 36f, 0f, false, false, -57.94f, -41f)
                horizontalLineToRelative(0f)
                arcToRelative(36f, 36f, 0f, false, false, -1.2f, 49.66f)
                lineTo(45.5f, 164.45f)
                arcToRelative(36f, 36f, 0f, false, false, -31f, 10.1f)
                horizontalLineToRelative(0f)
                arcToRelative(36f, 36f, 0f, true, false, 52.12f, 1.26f)
                lineToRelative(23.83f, -44.26f)
                arcTo(35.21f, 35.21f, 0f, false, false, 96f, 132f)
                arcToRelative(36.07f, 36.07f, 0f, false, false, 15.51f, -3.5f)
                lineToRelative(16f, 16f)
                arcToRelative(36f, 36f, 0f, true, false, 59.14f, -8.68f)
                lineTo(210.5f, 91.55f)
                arcTo(36.32f, 36.32f, 0f, false, false, 216f, 92f)
                arcToRelative(36f, 36f, 0f, false, false, 25.46f, -61.45f)
                close()
                moveToRelative(-154f, 57f)
                arcToRelative(12f, 12f, 0f, false, true, 17f, 17f)
                horizontalLineToRelative(0f)
                arcToRelative(12f, 12f, 0f, false, true, -17f, -17f)
                close()
                moveToRelative(-39f, 121f)
                arcToRelative(12f, 12f, 0f, true, true, 0f, -17f)
                arcTo(12f, 12f, 0f, false, true, 48.47f, 208.5f)
                close()
                moveToRelative(120f, -40f)
                arcToRelative(12f, 12f, 0f, true, true, 0f, -17f)
                arcTo(12f, 12f, 0f, false, true, 168.49f, 168.49f)
                close()
                moveToRelative(56f, -104f)
                arcToRelative(12f, 12f, 0f, true, true, 0f, -17f)
                arcTo(12f, 12f, 0f, false, true, 224.5f, 64.48f)
                close()
            }
        }.build()
        return _LineSegments!!
    }

@Suppress("ObjectPropertyName")
private var _LineSegments: ImageVector? = null
