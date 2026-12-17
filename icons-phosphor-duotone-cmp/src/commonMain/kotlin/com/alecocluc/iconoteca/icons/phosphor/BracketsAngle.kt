package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.BracketsAngle: ImageVector
    get() {
        if (_BracketsAngle != null) {
            return _BracketsAngle!!
        }
        _BracketsAngle = ImageVector.Builder(
            name = "BracketsAngle",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(232f, 128f)
                lineToRelative(-56f, 88f)
                horizontalLineTo(80f)
                lineTo(24f, 128f)
                lineTo(80f, 40f)
                horizontalLineToRelative(96f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(86.75f, 44.3f)
                lineTo(33.48f, 128f)
                lineToRelative(53.27f, 83.7f)
                arcToRelative(8f, 8f, 0f, false, true, -2.46f, 11.05f)
                arcTo(7.91f, 7.91f, 0f, false, true, 80f, 224f)
                arcToRelative(8f, 8f, 0f, false, true, -6.76f, -3.71f)
                lineToRelative(-56f, -88f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -8.59f)
                lineToRelative(56f, -88f)
                arcToRelative(8f, 8f, 0f, true, true, 13.5f, 8.59f)
                close()
                moveToRelative(152f, 79.41f)
                lineToRelative(-56f, -88f)
                arcToRelative(8f, 8f, 0f, true, false, -13.5f, 8.59f)
                lineTo(222.52f, 128f)
                lineToRelative(-53.27f, 83.7f)
                arcToRelative(8f, 8f, 0f, false, false, 2.46f, 11.05f)
                arcTo(7.91f, 7.91f, 0f, false, false, 176f, 224f)
                arcToRelative(8f, 8f, 0f, false, false, 6.76f, -3.71f)
                lineToRelative(56f, -88f)
                arcTo(8f, 8f, 0f, false, false, 238.75f, 123.71f)
                close()
            }
        }.build()
        return _BracketsAngle!!
    }

@Suppress("ObjectPropertyName")
private var _BracketsAngle: ImageVector? = null
