package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Ribbon32: ImageVector
    get() {
        if (_Ribbon32 != null) {
            return _Ribbon32!!
        }
        _Ribbon32 = ImageVector.Builder(
            name = "Ribbon32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 21.81f)
                verticalLineTo(29f)
                arcToRelative(1f, 1f, 0f, false, false, 1.51f, 0.86f)
                lineToRelative(4.49f, -2.7f)
                lineToRelative(4.49f, 2.7f)
                arcTo(1f, 1f, 0f, false, false, 22f, 29f)
                verticalLineToRelative(-7.19f)
                arcToRelative(11.45f, 11.45f, 0f, false, true, -12f, 0f)
                close()
                moveToRelative(12f, -1.8f)
                arcToRelative(9.96f, 9.96f, 0f, false, true, -12.36f, -0.3f)
                arcTo(10f, 10f, 0f, true, true, 22f, 20f)
                close()
            }
        }.build()
        return _Ribbon32!!
    }

@Suppress("ObjectPropertyName")
private var _Ribbon32: ImageVector? = null
