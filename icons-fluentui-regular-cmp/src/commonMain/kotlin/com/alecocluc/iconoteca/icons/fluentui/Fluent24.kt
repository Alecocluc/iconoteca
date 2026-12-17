package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Fluent24: ImageVector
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
                moveTo(11.91f, 2.08f)
                curveToRelative(0.22f, -0.1f, 0.46f, -0.1f, 0.68f, 0f)
                lineToRelative(6f, 3f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.34f)
                lineToRelative(-4.66f, 2.33f)
                lineToRelative(4.66f, 2.33f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.34f)
                lineTo(13f, 15.22f)
                verticalLineToRelative(6.03f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.15f, 0.64f)
                lineToRelative(-6f, -3.77f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.35f, -0.64f)
                verticalLineTo(5.75f)
                curveToRelative(0f, -0.28f, 0.16f, -0.54f, 0.41f, -0.67f)
                lineToRelative(6f, -3f)
                close()
                moveTo(7f, 6.22f)
                verticalLineToRelative(10.85f)
                lineToRelative(4.5f, 2.82f)
                verticalLineToRelative(-5.14f)
                curveToRelative(0f, -0.28f, 0.16f, -0.54f, 0.41f, -0.67f)
                lineToRelative(4.66f, -2.33f)
                lineToRelative(-4.66f, -2.33f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.34f)
                lineToRelative(4.66f, -2.33f)
                lineToRelative(-4.32f, -2.16f)
                lineTo(7f, 6.22f)
                close()
            }
        }.build()
        return _Fluent24!!
    }

@Suppress("ObjectPropertyName")
private var _Fluent24: ImageVector? = null
