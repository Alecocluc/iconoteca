package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Flash32: ImageVector
    get() {
        if (_Flash32 != null) {
            return _Flash32!!
        }
        _Flash32 = ImageVector.Builder(
            name = "Flash32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 2f)
                arcToRelative(2f, 2f, 0f, false, false, -1.9f, 1.37f)
                lineToRelative(-4f, 12f)
                arcTo(2f, 2f, 0f, false, false, 8f, 18f)
                horizontalLineToRelative(2.42f)
                lineToRelative(-2.3f, 8.82f)
                curveToRelative(-0.66f, 2.6f, 2.65f, 4.29f, 4.35f, 2.23f)
                lineToRelative(13.07f, -15.77f)
                arcTo(2f, 2f, 0f, false, false, 24f, 10f)
                horizontalLineToRelative(-3.11f)
                lineToRelative(1.98f, -5.3f)
                arcTo(2f, 2f, 0f, false, false, 21f, 2f)
                horizontalLineToRelative(-9f)
                close()
            }
        }.build()
        return _Flash32!!
    }

@Suppress("ObjectPropertyName")
private var _Flash32: ImageVector? = null
