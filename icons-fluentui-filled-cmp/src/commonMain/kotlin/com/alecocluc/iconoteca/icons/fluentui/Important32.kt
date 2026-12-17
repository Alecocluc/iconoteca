package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Important32: ImageVector
    get() {
        if (_Important32 != null) {
            return _Important32!!
        }
        _Important32 = ImageVector.Builder(
            name = "Important32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 8f)
                arcToRelative(6f, 6f, 0f, false, true, 12f, 0f)
                curveToRelative(0f, 3.52f, -1.99f, 8.54f, -3.16f, 11.19f)
                arcTo(3.08f, 3.08f, 0f, false, true, 16f, 21f)
                arcToRelative(3.08f, 3.08f, 0f, false, true, -2.84f, -1.81f)
                curveTo(11.99f, 16.54f, 10f, 11.52f, 10f, 8f)
                close()
                moveToRelative(6f, 22f)
                arcToRelative(3.5f, 3.5f, 0f, true, false, 0f, -7f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 0f, 7f)
                close()
            }
        }.build()
        return _Important32!!
    }

@Suppress("ObjectPropertyName")
private var _Important32: ImageVector? = null
