package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Fluent48: ImageVector
    get() {
        if (_Fluent48 != null) {
            return _Fluent48!!
        }
        _Fluent48 = ImageVector.Builder(
            name = "Fluent48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(23.83f, 4.16f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 1.34f, 0f)
                lineToRelative(12f, 6f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, 2.68f)
                lineToRelative(-9.32f, 4.66f)
                lineToRelative(9.32f, 4.66f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, 2.68f)
                lineTo(26f, 30.43f)
                verticalLineTo(42.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -2.3f, 1.27f)
                lineToRelative(-12f, -7.54f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -0.7f, -1.27f)
                verticalLineTo(11.5f)
                curveToRelative(0f, -0.57f, 0.32f, -1.09f, 0.83f, -1.34f)
                lineToRelative(12f, -6f)
                close()
                moveTo(14f, 12.43f)
                verticalLineToRelative(21.7f)
                lineToRelative(9f, 5.66f)
                verticalLineTo(29.5f)
                curveToRelative(0f, -0.57f, 0.32f, -1.08f, 0.83f, -1.34f)
                lineToRelative(9.32f, -4.66f)
                lineToRelative(-9.32f, -4.66f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, -2.68f)
                lineToRelative(9.32f, -4.66f)
                lineToRelative(-8.65f, -4.32f)
                lineTo(14f, 12.43f)
                close()
            }
        }.build()
        return _Fluent48!!
    }

@Suppress("ObjectPropertyName")
private var _Fluent48: ImageVector? = null
