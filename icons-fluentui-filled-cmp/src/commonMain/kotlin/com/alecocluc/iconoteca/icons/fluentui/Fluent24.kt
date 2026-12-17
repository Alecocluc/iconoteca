package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Fluent24: ImageVector
    get() {
        if (_Fluent24 != null) {
            return _Fluent24!!
        }
        _Fluent24 = ImageVector.Builder(
            name = "Fluent24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.59f, 2.08f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.68f, 0f)
                lineToRelative(-6f, 3f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.41f, 0.67f)
                verticalLineToRelative(11.73f)
                curveToRelative(0f, 0.26f, 0.13f, 0.5f, 0.35f, 0.64f)
                lineToRelative(6f, 3.77f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.15f, -0.64f)
                verticalLineToRelative(-6.03f)
                lineToRelative(5.59f, -2.8f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.34f)
                lineToRelative(-4.66f, -2.33f)
                lineToRelative(4.66f, -2.33f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.34f)
                lineToRelative(-6f, -3f)
                close()
            }
        }.build()
        return _Fluent24!!
    }

@Suppress("ObjectPropertyName")
private var _Fluent24: ImageVector? = null
