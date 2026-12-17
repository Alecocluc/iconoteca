package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.TagChevron: ImageVector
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
                moveTo(237.3f, 136.88f)
                lineToRelative(-42.66f, 64f)
                arcTo(16f, 16f, 0f, false, true, 181.33f, 208f)
                horizontalLineTo(24f)
                arcToRelative(8f, 8f, 0f, false, true, -6.58f, -12.55f)
                lineTo(64f, 128f)
                lineTo(17.42f, 60.55f)
                arcTo(8f, 8f, 0f, false, true, 24f, 48f)
                horizontalLineTo(181.33f)
                arcToRelative(16f, 16f, 0f, false, true, 13.31f, 7.12f)
                lineToRelative(42.66f, 64f)
                arcTo(16f, 16f, 0f, false, true, 237.3f, 136.88f)
                close()
            }
        }.build()
        return _TagChevron!!
    }

@Suppress("ObjectPropertyName")
private var _TagChevron: ImageVector? = null
