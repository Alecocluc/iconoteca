package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Syringe: ImageVector
    get() {
        if (_Syringe != null) {
            return _Syringe!!
        }
        _Syringe = ImageVector.Builder(
            name = "Syringe",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(236.24f, 67.76f)
                lineToRelative(-48f, -48f)
                arcToRelative(6f, 6f, 0f, false, false, -8.48f, 8.48f)
                lineTo(199.51f, 48f)
                lineTo(168f, 79.51f)
                lineTo(132.24f, 43.76f)
                arcToRelative(6f, 6f, 0f, true, false, -8.48f, 8.48f)
                lineTo(131.51f, 60f)
                lineTo(46.1f, 145.41f)
                arcToRelative(13.94f, 13.94f, 0f, false, false, -4.1f, 9.9f)
                verticalLineToRelative(50.2f)
                lineTo(19.76f, 227.76f)
                arcToRelative(6f, 6f, 0f, true, false, 8.48f, 8.48f)
                lineTo(50.49f, 214f)
                horizontalLineToRelative(50.2f)
                arcToRelative(13.94f, 13.94f, 0f, false, false, 9.9f, -4.1f)
                lineTo(196f, 124.49f)
                lineToRelative(7.76f, 7.75f)
                arcToRelative(6f, 6f, 0f, false, false, 8.48f, -8.48f)
                lineTo(176.49f, 88f)
                lineTo(208f, 56.49f)
                lineToRelative(19.76f, 19.75f)
                arcToRelative(6f, 6f, 0f, false, false, 8.48f, -8.48f)
                close()
                moveTo(102.1f, 201.41f)
                arcToRelative(2f, 2f, 0f, false, true, -1.41f, 0.59f)
                horizontalLineTo(54f)
                verticalLineTo(155.31f)
                arcToRelative(2f, 2f, 0f, false, true, 0.59f, -1.41f)
                lineTo(74f, 134.49f)
                lineToRelative(21.76f, 21.75f)
                arcToRelative(6f, 6f, 0f, true, false, 8.48f, -8.48f)
                lineTo(82.49f, 126f)
                lineTo(98f, 110.49f)
                lineToRelative(21.76f, 21.75f)
                arcToRelative(6f, 6f, 0f, false, false, 8.48f, -8.48f)
                lineTo(106.49f, 102f)
                lineTo(140f, 68.49f)
                lineTo(187.51f, 116f)
                close()
            }
        }.build()
        return _Syringe!!
    }

@Suppress("ObjectPropertyName")
private var _Syringe: ImageVector? = null
