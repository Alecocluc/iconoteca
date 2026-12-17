package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Light.Autocorrect32: ImageVector
    get() {
        if (_Autocorrect32 != null) {
            return _Autocorrect32!!
        }
        _Autocorrect32 = ImageVector.Builder(
            name = "Autocorrect32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.9f, 7.15f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 4.2f, 0f)
                lineTo(21.85f, 13f)
                horizontalLineTo(19.5f)
                arcToRelative(6.5f, 6.5f, 0f, true, false, 5.26f, 2.68f)
                lineTo(23.68f, 14f)
                horizontalLineToRelative(5.82f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, -1f)
                horizontalLineToRelative(-6.46f)
                lineToRelative(-4.1f, -6.39f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, -5.89f, 0f)
                lineTo(2.08f, 23.73f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.84f, 0.54f)
                lineTo(13.9f, 7.15f)
                close()
                moveToRelative(10.03f, 9.1f)
                lineToRelative(0.39f, 0.6f)
                arcToRelative(5.5f, 5.5f, 0f, true, true, -0.38f, -0.6f)
                close()
            }
        }.build()
        return _Autocorrect32!!
    }

@Suppress("ObjectPropertyName")
private var _Autocorrect32: ImageVector? = null
