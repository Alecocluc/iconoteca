package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.TagChevron: ImageVector
    get() {
        if (_TagChevron != null) {
            return _TagChevron!!
        }
        _TagChevron = ImageVector.Builder(
            name = "TagChevron",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(240.63f, 116.91f)
                lineTo(198f, 52.91f)
                arcTo(19.93f, 19.93f, 0f, false, false, 181.32f, 44f)
                horizontalLineTo(24f)
                arcToRelative(12f, 12f, 0f, false, false, -9.88f, 18.82f)
                lineToRelative(45f, 65.18f)
                lineToRelative(-45f, 65.18f)
                arcTo(12f, 12f, 0f, false, false, 24f, 212f)
                horizontalLineTo(181.32f)
                arcTo(19.93f, 19.93f, 0f, false, false, 198f, 203.09f)
                lineToRelative(42.67f, -64f)
                arcTo(19.94f, 19.94f, 0f, false, false, 240.63f, 116.91f)
                close()
                moveTo(179.18f, 188f)
                horizontalLineTo(46.87f)
                lineToRelative(33.65f, -48.74f)
                arcToRelative(1.63f, 1.63f, 0f, false, false, 0.11f, -0.17f)
                arcToRelative(19.91f, 19.91f, 0f, false, false, 0f, -22.18f)
                arcToRelative(1.63f, 1.63f, 0f, false, false, -0.11f, -0.17f)
                lineTo(46.87f, 68f)
                horizontalLineTo(179.18f)
                lineToRelative(40f, 60f)
                close()
            }
        }.build()
        return _TagChevron!!
    }

@Suppress("ObjectPropertyName")
private var _TagChevron: ImageVector? = null
