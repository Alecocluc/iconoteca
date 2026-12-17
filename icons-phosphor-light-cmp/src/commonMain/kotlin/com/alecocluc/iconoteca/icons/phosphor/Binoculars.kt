package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Binoculars: ImageVector
    get() {
        if (_Binoculars != null) {
            return _Binoculars!!
        }
        _Binoculars = ImageVector.Builder(
            name = "Binoculars",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(233f, 147.24f)
                lineTo(191.43f, 52.6f)
                arcToRelative(6f, 6f, 0f, false, false, -1.25f, -1.83f)
                arcToRelative(30f, 30f, 0f, false, false, -42.42f, 0f)
                arcTo(6f, 6f, 0f, false, false, 146f, 55f)
                verticalLineTo(82f)
                horizontalLineTo(110f)
                verticalLineTo(55f)
                arcToRelative(6f, 6f, 0f, false, false, -1.76f, -4.25f)
                arcToRelative(30f, 30f, 0f, false, false, -42.42f, 0f)
                arcToRelative(6f, 6f, 0f, false, false, -1.25f, 1.83f)
                lineTo(23f, 147.24f)
                arcTo(46f, 46f, 0f, true, false, 110f, 168f)
                verticalLineTo(94f)
                horizontalLineToRelative(36f)
                verticalLineToRelative(74f)
                arcToRelative(46f, 46f, 0f, true, false, 87f, -20.76f)
                close()
                moveTo(64f, 202f)
                arcToRelative(34f, 34f, 0f, true, true, 34f, -34f)
                arcTo(34f, 34f, 0f, false, true, 64f, 202f)
                close()
                moveToRelative(0f, -80f)
                arcToRelative(45.77f, 45.77f, 0f, false, false, -18.55f, 3.92f)
                lineTo(75.06f, 58.54f)
                arcTo(18f, 18f, 0f, false, true, 98f, 57.71f)
                verticalLineTo(137f)
                arcTo(45.89f, 45.89f, 0f, false, false, 64f, 122f)
                close()
                moveToRelative(94f, -64.28f)
                arcToRelative(18f, 18f, 0f, false, true, 22.94f, 0.83f)
                lineToRelative(29.61f, 67.37f)
                arcTo(45.9f, 45.9f, 0f, false, false, 158f, 137f)
                close()
                moveTo(192f, 202f)
                arcToRelative(34f, 34f, 0f, true, true, 34f, -34f)
                arcTo(34f, 34f, 0f, false, true, 192f, 202f)
                close()
            }
        }.build()
        return _Binoculars!!
    }

@Suppress("ObjectPropertyName")
private var _Binoculars: ImageVector? = null
