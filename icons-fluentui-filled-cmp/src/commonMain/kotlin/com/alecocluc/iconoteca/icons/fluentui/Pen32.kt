package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Pen32: ImageVector
    get() {
        if (_Pen32 != null) {
            return _Pen32!!
        }
        _Pen32 = ImageVector.Builder(
            name = "Pen32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21.65f, 3.43f)
                arcToRelative(4.89f, 4.89f, 0f, true, true, 6.91f, 6.92f)
                lineToRelative(-0.9f, 0.9f)
                lineToRelative(0.28f, 0.27f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, 0f, 4.95f)
                lineToRelative(-2.23f, 2.24f)
                arcToRelative(1f, 1f, 0f, false, true, -1.42f, -1.42f)
                lineToRelative(2.24f, -2.23f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, -2.12f)
                lineToRelative(-0.28f, -0.28f)
                lineToRelative(-14.98f, 14.98f)
                curveToRelative(-0.5f, 0.5f, -1.14f, 0.86f, -1.84f, 1f)
                lineToRelative(-6.22f, 1.34f)
                arcToRelative(1f, 1f, 0f, false, true, -1.19f, -1.19f)
                lineToRelative(1.34f, -6.22f)
                curveToRelative(0.14f, -0.7f, 0.5f, -1.34f, 1f, -1.84f)
                lineToRelative(17.29f, -17.3f)
                close()
            }
        }.build()
        return _Pen32!!
    }

@Suppress("ObjectPropertyName")
private var _Pen32: ImageVector? = null
