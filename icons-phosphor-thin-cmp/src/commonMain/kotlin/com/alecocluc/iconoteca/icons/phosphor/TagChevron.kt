package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.TagChevron: ImageVector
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
                moveTo(234f, 121.34f)
                lineToRelative(-42.67f, -64f)
                arcToRelative(12f, 12f, 0f, false, false, -10f, -5.34f)
                horizontalLineTo(24f)
                arcToRelative(4f, 4f, 0f, false, false, -3.29f, 6.27f)
                lineToRelative(46.61f, 67.51f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, 4.39f)
                lineTo(20.71f, 197.73f)
                arcTo(4f, 4f, 0f, false, false, 24f, 204f)
                horizontalLineTo(181.33f)
                arcToRelative(12f, 12f, 0f, false, false, 10f, -5.34f)
                lineToRelative(42.67f, -64f)
                arcTo(12f, 12f, 0f, false, false, 234f, 121.34f)
                close()
                moveToRelative(-6.66f, 8.88f)
                lineToRelative(-42.66f, 64f)
                arcToRelative(4f, 4f, 0f, false, true, -3.33f, 1.78f)
                horizontalLineTo(31.62f)
                lineTo(74f, 134.66f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -13.37f)
                lineTo(31.62f, 60f)
                horizontalLineTo(181.33f)
                arcToRelative(4f, 4f, 0f, false, true, 3.33f, 1.78f)
                lineToRelative(42.66f, 64f)
                arcTo(4f, 4f, 0f, false, true, 227.32f, 130.22f)
                close()
            }
        }.build()
        return _TagChevron!!
    }

@Suppress("ObjectPropertyName")
private var _TagChevron: ImageVector? = null
