package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Radical: ImageVector
    get() {
        if (_Radical != null) {
            return _Radical!!
        }
        _Radical = ImageVector.Builder(
            name = "Radical",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(236f, 72f)
                verticalLineTo(96f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                verticalLineTo(76f)
                horizontalLineTo(122.77f)
                lineToRelative(-47f, 125.4f)
                arcToRelative(4f, 4f, 0f, false, true, -7.49f, 0f)
                lineToRelative(-48f, -128f)
                arcToRelative(4f, 4f, 0f, false, true, 7.49f, -2.81f)
                lineTo(72f, 188.61f)
                lineToRelative(44.26f, -118f)
                arcTo(4f, 4f, 0f, false, true, 120f, 68f)
                horizontalLineTo(232f)
                arcTo(4f, 4f, 0f, false, true, 236f, 72f)
                close()
            }
        }.build()
        return _Radical!!
    }

@Suppress("ObjectPropertyName")
private var _Radical: ImageVector? = null
