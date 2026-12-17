package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.TextHThree: ImageVector
    get() {
        if (_TextHThree != null) {
            return _TextHThree!!
        }
        _TextHThree = ImageVector.Builder(
            name = "TextHThree",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(246f, 180f)
                arcToRelative(34f, 34f, 0f, false, true, -58.29f, 23.79f)
                arcToRelative(6f, 6f, 0f, false, true, 8.58f, -8.39f)
                arcTo(22f, 22f, 0f, true, false, 212f, 158f)
                arcToRelative(6f, 6f, 0f, false, true, -4.92f, -9.44f)
                lineTo(228.48f, 118f)
                horizontalLineTo(192f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineToRelative(48f)
                arcToRelative(6f, 6f, 0f, false, true, 4.91f, 9.44f)
                lineToRelative(-22.52f, 32.18f)
                arcTo(34.06f, 34.06f, 0f, false, true, 246f, 180f)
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
        return _TextHThree!!
    }

@Suppress("ObjectPropertyName")
private var _TextHThree: ImageVector? = null
