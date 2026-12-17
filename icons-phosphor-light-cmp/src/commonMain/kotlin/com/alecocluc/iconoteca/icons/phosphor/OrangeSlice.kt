package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.OrangeSlice: ImageVector
    get() {
        if (_OrangeSlice != null) {
            return _OrangeSlice!!
        }
        _OrangeSlice = ImageVector.Builder(
            name = "OrangeSlice",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(248f, 82f)
                horizontalLineTo(8f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, 6f)
                arcToRelative(126f, 126f, 0f, false, false, 252f, 0f)
                arcTo(6f, 6f, 0f, false, false, 248f, 82f)
                close()
                moveTo(74.46f, 150f)
                lineTo(122f, 102.48f)
                verticalLineToRelative(67.28f)
                arcTo(81.66f, 81.66f, 0f, false, true, 74.46f, 150f)
                close()
                moveTo(66f, 141.54f)
                arcTo(81.66f, 81.66f, 0f, false, true, 46.24f, 94f)
                horizontalLineToRelative(67.28f)
                close()
                moveToRelative(68f, -39.06f)
                lineTo(181.54f, 150f)
                arcTo(81.66f, 81.66f, 0f, false, true, 134f, 169.76f)
                close()
                moveToRelative(56f, 39.06f)
                lineTo(142.48f, 94f)
                horizontalLineToRelative(67.28f)
                arcTo(81.66f, 81.66f, 0f, false, true, 190f, 141.54f)
                close()
                moveTo(128f, 202f)
                arcTo(114.14f, 114.14f, 0f, false, true, 14.16f, 94f)
                horizontalLineToRelative(20f)
                arcToRelative(94f, 94f, 0f, false, false, 187.6f, 0f)
                horizontalLineToRelative(20f)
                arcTo(114.14f, 114.14f, 0f, false, true, 128f, 202f)
                close()
            }
        }.build()
        return _OrangeSlice!!
    }

@Suppress("ObjectPropertyName")
private var _OrangeSlice: ImageVector? = null
