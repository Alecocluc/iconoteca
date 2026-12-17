package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.TagChevron: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(230.66f, 132.44f)
                lineToRelative(-42.67f, 64f)
                arcToRelative(8f, 8f, 0f, false, true, -6.66f, 3.56f)
                horizontalLineTo(24f)
                lineToRelative(46.65f, -67.56f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -8.88f)
                lineTo(24f, 56f)
                horizontalLineTo(181.33f)
                arcTo(8f, 8f, 0f, false, true, 188f, 59.56f)
                lineToRelative(42.67f, 64f)
                arcTo(8f, 8f, 0f, false, true, 230.66f, 132.44f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(237.3f, 119.12f)
                lineToRelative(-42.66f, -64f)
                arcTo(16f, 16f, 0f, false, false, 181.33f, 48f)
                horizontalLineTo(24f)
                arcToRelative(8f, 8f, 0f, false, false, -6.58f, 12.55f)
                lineTo(64f, 128f)
                lineTo(17.42f, 195.45f)
                arcTo(8f, 8f, 0f, false, false, 24f, 208f)
                horizontalLineTo(181.33f)
                arcToRelative(16f, 16f, 0f, false, false, 13.31f, -7.12f)
                lineToRelative(42.66f, -64f)
                arcTo(16f, 16f, 0f, false, false, 237.3f, 119.12f)
                close()
                moveToRelative(-56f, 72.88f)
                horizontalLineTo(39.25f)
                lineToRelative(38f, -55f)
                lineToRelative(0.08f, -0.1f)
                arcToRelative(16f, 16f, 0f, false, false, 0f, -17.76f)
                lineToRelative(-0.08f, -0.1f)
                lineToRelative(-38f, -55f)
                horizontalLineTo(181.33f)
                lineTo(224f, 128f)
                close()
            }
        }.build()
        return _TagChevron!!
    }

@Suppress("ObjectPropertyName")
private var _TagChevron: ImageVector? = null
