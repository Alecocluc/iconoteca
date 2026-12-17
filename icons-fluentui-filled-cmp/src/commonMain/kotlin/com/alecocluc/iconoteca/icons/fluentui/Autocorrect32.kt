package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Autocorrect32: ImageVector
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
                moveTo(15.16f, 7.9f)
                arcToRelative(1f, 1f, 0f, false, true, 1.68f, 0f)
                lineToRelative(3.35f, 5.1f)
                horizontalLineToRelative(-0.69f)
                arcToRelative(6.5f, 6.5f, 0f, true, false, 5.56f, 3.12f)
                lineToRelative(-0.37f, -0.62f)
                horizontalLineToRelative(4.06f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, -2.5f)
                horizontalLineToRelative(-5.57f)
                lineToRelative(-4.26f, -6.47f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, -5.84f, 0f)
                lineTo(2.2f, 23.06f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 2.08f, 1.38f)
                lineTo(15.16f, 7.9f)
                close()
                moveToRelative(0.34f, 11.6f)
                arcToRelative(4f, 4f, 0f, true, true, 8f, 0f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                close()
            }
        }.build()
        return _Autocorrect32!!
    }

@Suppress("ObjectPropertyName")
private var _Autocorrect32: ImageVector? = null
