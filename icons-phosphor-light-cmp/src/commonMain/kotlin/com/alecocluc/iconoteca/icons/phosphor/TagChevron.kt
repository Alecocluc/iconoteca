package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.TagChevron: ImageVector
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
                moveTo(235.64f, 120.23f)
                lineTo(193f, 56.23f)
                arcTo(14f, 14f, 0f, false, false, 181.33f, 50f)
                horizontalLineTo(24f)
                arcToRelative(6f, 6f, 0f, false, false, -4.94f, 9.41f)
                lineToRelative(46.6f, 67.48f)
                arcToRelative(2f, 2f, 0f, false, true, 0f, 2.14f)
                lineTo(19.06f, 196.59f)
                arcTo(6f, 6f, 0f, false, false, 24f, 206f)
                horizontalLineTo(181.33f)
                arcTo(14f, 14f, 0f, false, false, 193f, 199.77f)
                lineToRelative(42.67f, -64f)
                arcTo(14f, 14f, 0f, false, false, 235.64f, 120.23f)
                close()
                moveToRelative(-10f, 8.88f)
                lineToRelative(-42.67f, 64f)
                arcToRelative(2f, 2f, 0f, false, true, -1.66f, 0.89f)
                horizontalLineTo(35.43f)
                lineToRelative(40.21f, -58.23f)
                arcToRelative(14f, 14f, 0f, false, false, 0f, -15.62f)
                lineTo(35.43f, 62f)
                horizontalLineToRelative(145.9f)
                arcToRelative(2f, 2f, 0f, false, true, 1.66f, 0.89f)
                lineToRelative(42.67f, 64f)
                arcTo(2f, 2f, 0f, false, true, 225.66f, 129.11f)
                close()
            }
        }.build()
        return _TagChevron!!
    }

@Suppress("ObjectPropertyName")
private var _TagChevron: ImageVector? = null
