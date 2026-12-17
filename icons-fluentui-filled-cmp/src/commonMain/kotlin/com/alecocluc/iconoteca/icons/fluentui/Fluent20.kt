package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Fluent20: ImageVector
    get() {
        if (_Fluent20 != null) {
            return _Fluent20!!
        }
        _Fluent20 = ImageVector.Builder(
            name = "Fluent20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.72f, 2.05f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.44f, 0f)
                lineToRelative(-5f, 2.5f)
                arcTo(0.5f, 0.5f, 0f, false, false, 5f, 5f)
                verticalLineToRelative(9.5f)
                curveToRelative(0f, 0.18f, 0.1f, 0.34f, 0.24f, 0.43f)
                lineToRelative(5f, 3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.76f, -0.43f)
                verticalLineToRelative(-4.7f)
                lineToRelative(4.72f, -2.35f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.9f)
                lineToRelative(-4.1f, -2.05f)
                lineToRelative(4.1f, -2.05f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.9f)
                lineToRelative(-5f, -2.5f)
                close()
            }
        }.build()
        return _Fluent20!!
    }

@Suppress("ObjectPropertyName")
private var _Fluent20: ImageVector? = null
