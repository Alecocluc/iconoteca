package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.LineSegment: ImageVector
    get() {
        if (_LineSegment != null) {
            return _LineSegment!!
        }
        _LineSegment = ImageVector.Builder(
            name = "LineSegment",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(81f, 175f)
                arcTo(24f, 24f, 0f, true, true, 47f, 175f)
                arcTo(24f, 24f, 0f, false, true, 81f, 175f)
                close()
                moveTo(209f, 47f)
                arcTo(24f, 24f, 0f, true, false, 209f, 81f)
                arcTo(24f, 24f, 0f, false, false, 209f, 47f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(214.64f, 41.36f)
                arcToRelative(32f, 32f, 0f, false, false, -50.2f, 38.89f)
                lineTo(80.25f, 164.44f)
                arcToRelative(32.06f, 32.06f, 0f, false, false, -38.89f, 4.94f)
                horizontalLineToRelative(0f)
                arcToRelative(32f, 32f, 0f, true, false, 50.2f, 6.37f)
                lineToRelative(84.19f, -84.19f)
                arcToRelative(32f, 32f, 0f, false, false, 38.89f, -50.2f)
                close()
                moveToRelative(-139.33f, 162f)
                arcToRelative(16f, 16f, 0f, false, true, -22.64f, -22.64f)
                horizontalLineToRelative(0f)
                arcToRelative(16f, 16f, 0f, false, true, 22.63f, 0f)
                horizontalLineToRelative(0f)
                arcTo(16f, 16f, 0f, false, true, 75.31f, 203.33f)
                close()
                moveToRelative(128f, -128f)
                arcToRelative(16f, 16f, 0f, true, true, 0f, -22.63f)
                arcTo(16f, 16f, 0f, false, true, 203.33f, 75.3f)
                close()
            }
        }.build()
        return _LineSegment!!
    }

@Suppress("ObjectPropertyName")
private var _LineSegment: ImageVector? = null
