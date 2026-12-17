package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Next32: ImageVector
    get() {
        if (_Next32 != null) {
            return _Next32!!
        }
        _Next32 = ImageVector.Builder(
            name = "Next32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(26f, 5f)
                arcToRelative(1f, 1f, 0f, true, true, 2f, 0f)
                verticalLineToRelative(22f)
                arcToRelative(1f, 1f, 0f, false, true, -2f, 0f)
                verticalLineTo(5f)
                close()
                moveTo(4f, 6.5f)
                curveToRelative(0f, -2f, 2.24f, -3.19f, 3.9f, -2.07f)
                lineToRelative(14f, 9.43f)
                arcTo(2.5f, 2.5f, 0f, false, true, 21.9f, 18f)
                lineToRelative(-14f, 9.56f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4f, 25.5f)
                verticalLineToRelative(-19f)
                close()
            }
        }.build()
        return _Next32!!
    }

@Suppress("ObjectPropertyName")
private var _Next32: ImageVector? = null
