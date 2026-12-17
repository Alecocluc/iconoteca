package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Fluent48: ImageVector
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
                moveTo(25.17f, 4.16f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -1.34f, 0f)
                lineToRelative(-12f, 6f)
                curveToRelative(-0.5f, 0.26f, -0.83f, 0.78f, -0.83f, 1.35f)
                verticalLineToRelative(23.45f)
                curveToRelative(0f, 0.52f, 0.27f, 1f, 0.7f, 1.27f)
                lineToRelative(12f, 7.54f)
                arcTo(1.5f, 1.5f, 0f, false, false, 26f, 42.5f)
                verticalLineTo(30.43f)
                lineToRelative(11.17f, -5.58f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, -2.69f)
                lineToRelative(-9.32f, -4.65f)
                lineToRelative(9.32f, -4.66f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, -2.69f)
                lineToRelative(-12f, -6f)
                close()
            }
        }.build()
        return _Fluent48!!
    }

@Suppress("ObjectPropertyName")
private var _Fluent48: ImageVector? = null
