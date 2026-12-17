package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Regular.TextHTwo: ImageVector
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
                moveTo(152f, 56f)
                verticalLineTo(176f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(124f)
                horizontalLineTo(48f)
                verticalLineToRelative(52f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(56f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                verticalLineToRelative(52f)
                horizontalLineToRelative(88f)
                verticalLineTo(56f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                close()
                moveToRelative(88f, 144f)
                horizontalLineTo(208f)
                lineToRelative(33.55f, -44.74f)
                arcToRelative(32f, 32f, 0f, true, false, -55.73f, -29.93f)
                arcToRelative(8f, 8f, 0f, true, false, 15.08f, 5.34f)
                arcToRelative(16.28f, 16.28f, 0f, false, true, 2.32f, -4.3f)
                arcToRelative(16f, 16f, 0f, true, true, 25.54f, 19.27f)
                lineTo(185.6f, 203.2f)
                arcTo(8f, 8f, 0f, false, false, 192f, 216f)
                horizontalLineToRelative(48f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                close()
            }
        }.build()
        return _TextHTwo!!
    }

@Suppress("ObjectPropertyName")
private var _TextHTwo: ImageVector? = null
