package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.LineSegment: ImageVector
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
            ) {
                moveTo(217.47f, 38.53f)
                arcToRelative(36f, 36f, 0f, false, false, -57.95f, 41f)
                lineToRelative(-80f, 80f)
                arcToRelative(36.07f, 36.07f, 0f, false, false, -41f, 7f)
                horizontalLineToRelative(0f)
                arcToRelative(36f, 36f, 0f, true, false, 58f, 9.95f)
                lineToRelative(80f, -80f)
                arcToRelative(36f, 36f, 0f, false, false, 41f, -57.95f)
                close()
                moveToRelative(-145f, 162f)
                arcToRelative(12f, 12f, 0f, true, true, 0f, -17f)
                arcTo(12f, 12f, 0f, false, true, 72.48f, 200.5f)
                close()
                moveToRelative(128f, -128f)
                arcToRelative(12f, 12f, 0f, false, true, -17f, 0f)
                horizontalLineToRelative(0f)
                arcToRelative(12f, 12f, 0f, true, true, 17f, 0f)
                close()
            }
        }.build()
        return _LineSegment!!
    }

@Suppress("ObjectPropertyName")
private var _LineSegment: ImageVector? = null
