package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.TextHTwo: ImageVector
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
                moveTo(150f, 56f)
                verticalLineTo(176f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                verticalLineTo(122f)
                horizontalLineTo(46f)
                verticalLineToRelative(54f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                verticalLineTo(56f)
                arcToRelative(6f, 6f, 0f, false, true, 12f, 0f)
                verticalLineToRelative(54f)
                horizontalLineToRelative(92f)
                verticalLineTo(56f)
                arcToRelative(6f, 6f, 0f, false, true, 12f, 0f)
                close()
                moveToRelative(90f, 146f)
                horizontalLineTo(204f)
                lineTo(240f, 154.05f)
                arcTo(30f, 30f, 0f, true, false, 187.71f, 126f)
                arcTo(6f, 6f, 0f, true, false, 199f, 130f)
                arcToRelative(18f, 18f, 0f, false, true, 14.47f, -11.82f)
                arcToRelative(18f, 18f, 0f, false, true, 16.87f, 28.66f)
                lineTo(187.2f, 204.4f)
                arcTo(6f, 6f, 0f, false, false, 192f, 214f)
                horizontalLineToRelative(48f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                close()
            }
        }.build()
        return _TextHTwo!!
    }

@Suppress("ObjectPropertyName")
private var _TextHTwo: ImageVector? = null
