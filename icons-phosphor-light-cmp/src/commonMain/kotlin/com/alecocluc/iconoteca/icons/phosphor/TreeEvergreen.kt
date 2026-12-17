package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.TreeEvergreen: ImageVector
    get() {
        if (_TreeEvergreen != null) {
            return _TreeEvergreen!!
        }
        _TreeEvergreen = ImageVector.Builder(
            name = "TreeEvergreen",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(228.74f, 188.32f)
                lineTo(180.27f, 126f)
                horizontalLineTo(208f)
                arcToRelative(6f, 6f, 0f, false, false, 4.76f, -9.66f)
                lineToRelative(-80f, -104f)
                arcToRelative(6f, 6f, 0f, false, false, -9.52f, 0f)
                lineToRelative(-80f, 104f)
                arcTo(6f, 6f, 0f, false, false, 48f, 126f)
                horizontalLineTo(75.73f)
                lineTo(27.26f, 188.32f)
                arcTo(6f, 6f, 0f, false, false, 32f, 198f)
                horizontalLineToRelative(90f)
                verticalLineToRelative(42f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(198f)
                horizontalLineToRelative(90f)
                arcToRelative(6f, 6f, 0f, false, false, 4.74f, -9.68f)
                close()
                moveTo(44.27f, 186f)
                lineToRelative(48.47f, -62.32f)
                arcTo(6f, 6f, 0f, false, false, 88f, 114f)
                horizontalLineTo(60.19f)
                lineTo(128f, 25.84f)
                lineTo(195.81f, 114f)
                horizontalLineTo(168f)
                arcToRelative(6f, 6f, 0f, false, false, -4.74f, 9.68f)
                lineTo(211.73f, 186f)
                close()
            }
        }.build()
        return _TreeEvergreen!!
    }

@Suppress("ObjectPropertyName")
private var _TreeEvergreen: ImageVector? = null
