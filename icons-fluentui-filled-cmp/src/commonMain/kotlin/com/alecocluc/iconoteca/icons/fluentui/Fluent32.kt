package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Fluent32: ImageVector
    get() {
        if (_Fluent32 != null) {
            return _Fluent32!!
        }
        _Fluent32 = ImageVector.Builder(
            name = "Fluent32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.45f, 2.1f)
                arcToRelative(1f, 1f, 0f, false, false, -0.9f, 0f)
                lineToRelative(-8f, 4f)
                arcTo(1f, 1f, 0f, false, false, 8f, 7f)
                verticalLineToRelative(17.5f)
                curveToRelative(0f, 0.36f, 0.2f, 0.7f, 0.51f, 0.87f)
                lineToRelative(8f, 4.5f)
                arcTo(1f, 1f, 0f, false, false, 18f, 29f)
                verticalLineToRelative(-9.38f)
                lineToRelative(7.45f, -3.73f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -1.78f)
                lineTo(19.24f, 11f)
                lineToRelative(6.2f, -3.1f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -1.8f)
                lineToRelative(-8f, -4f)
                close()
            }
        }.build()
        return _Fluent32!!
    }

@Suppress("ObjectPropertyName")
private var _Fluent32: ImageVector? = null
