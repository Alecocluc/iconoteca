package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.TextHTwo: ImageVector
    get() {
        if (_TextHTwo != null) {
            return _TextHTwo!!
        }
        _TextHTwo = ImageVector.Builder(
            name = "TextHTwo",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(156f, 56f)
                verticalLineTo(176f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                verticalLineTo(128f)
                horizontalLineTo(52f)
                verticalLineToRelative(48f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                verticalLineTo(56f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                verticalLineToRelative(48f)
                horizontalLineToRelative(80f)
                verticalLineTo(56f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                close()
                moveToRelative(84f, 140f)
                horizontalLineTo(216f)
                lineToRelative(28.74f, -38.33f)
                arcTo(36f, 36f, 0f, true, false, 182.05f, 124f)
                arcToRelative(12f, 12f, 0f, false, false, 22.63f, 8f)
                arcToRelative(11.67f, 11.67f, 0f, false, true, 1.73f, -3.22f)
                arcToRelative(12f, 12f, 0f, true, true, 19.15f, 14.46f)
                lineTo(182.4f, 200.8f)
                arcTo(12f, 12f, 0f, false, false, 192f, 220f)
                horizontalLineToRelative(48f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                close()
            }
        }.build()
        return _TextHTwo!!
    }

@Suppress("ObjectPropertyName")
private var _TextHTwo: ImageVector? = null
