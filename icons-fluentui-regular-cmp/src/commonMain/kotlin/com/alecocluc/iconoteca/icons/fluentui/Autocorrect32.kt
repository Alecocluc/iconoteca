package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Autocorrect32: ImageVector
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
                moveTo(14.74f, 7.69f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 2.52f, 0f)
                lineTo(20.7f, 13f)
                horizontalLineToRelative(-1.2f)
                arcToRelative(6.5f, 6.5f, 0f, true, false, 5.3f, 2.75f)
                lineToRelative(-0.46f, -0.75f)
                horizontalLineTo(29f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineToRelative(-5.92f)
                lineToRelative(-4.14f, -6.4f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, -5.88f, 0f)
                lineTo(2.16f, 23.45f)
                arcToRelative(1f, 1f, 0f, true, false, 1.68f, 1.1f)
                lineToRelative(10.9f, -16.86f)
                close()
                moveTo(15f, 19.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, 9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -9f, 0f)
                close()
            }
        }.build()
        return _Autocorrect32!!
    }

@Suppress("ObjectPropertyName")
private var _Autocorrect32: ImageVector? = null
