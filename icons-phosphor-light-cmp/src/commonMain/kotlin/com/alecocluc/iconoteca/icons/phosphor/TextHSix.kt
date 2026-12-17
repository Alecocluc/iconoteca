package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.TextHSix: ImageVector
    get() {
        if (_TextHSix != null) {
            return _TextHSix!!
        }
        _TextHSix = ImageVector.Builder(
            name = "TextHSix",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(212f, 146f)
                arcToRelative(34.5f, 34.5f, 0f, false, false, -5.6f, 0.47f)
                lineToRelative(18.75f, -31.39f)
                arcToRelative(6f, 6f, 0f, false, false, -10.3f, -6.16f)
                lineToRelative(-32.25f, 54f)
                lineToRelative(-0.22f, 0.41f)
                arcTo(34f, 34f, 0f, true, false, 212f, 146f)
                close()
                moveToRelative(0f, 56f)
                arcToRelative(22f, 22f, 0f, true, true, 22f, -22f)
                arcTo(22f, 22f, 0f, false, true, 212f, 202f)
                close()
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
            }
        }.build()
        return _TextHSix!!
    }

@Suppress("ObjectPropertyName")
private var _TextHSix: ImageVector? = null
