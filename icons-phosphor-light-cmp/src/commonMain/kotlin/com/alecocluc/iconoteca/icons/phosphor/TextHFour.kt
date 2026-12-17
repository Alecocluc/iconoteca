package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.TextHFour: ImageVector
    get() {
        if (_TextHFour != null) {
            return _TextHFour!!
        }
        _TextHFour = ImageVector.Builder(
            name = "TextHFour",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(254f, 176f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, 6f)
                horizontalLineTo(238f)
                verticalLineToRelative(26f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                verticalLineTo(182f)
                horizontalLineTo(184f)
                arcToRelative(6f, 6f, 0f, false, true, -5.69f, -7.9f)
                lineToRelative(24f, -72f)
                arcToRelative(6f, 6f, 0f, true, true, 11.38f, 3.8f)
                lineTo(192.32f, 170f)
                horizontalLineTo(226f)
                verticalLineTo(144f)
                arcToRelative(6f, 6f, 0f, false, true, 12f, 0f)
                verticalLineToRelative(26f)
                horizontalLineToRelative(10f)
                arcTo(6f, 6f, 0f, false, true, 254f, 176f)
                close()
                moveTo(144f, 50f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, 6f)
                verticalLineToRelative(54f)
                horizontalLineTo(46f)
                verticalLineTo(56f)
                arcToRelative(6f, 6f, 0f, false, false, -12f, 0f)
                verticalLineTo(176f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(122f)
                horizontalLineToRelative(92f)
                verticalLineToRelative(54f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(56f)
                arcTo(6f, 6f, 0f, false, false, 144f, 50f)
                close()
            }
        }.build()
        return _TextHFour!!
    }

@Suppress("ObjectPropertyName")
private var _TextHFour: ImageVector? = null
