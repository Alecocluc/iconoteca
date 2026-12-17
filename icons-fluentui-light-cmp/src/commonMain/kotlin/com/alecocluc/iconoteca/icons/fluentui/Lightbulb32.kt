package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Light.Lightbulb32: ImageVector
    get() {
        if (_Lightbulb32 != null) {
            return _Lightbulb32!!
        }
        _Lightbulb32 = ImageVector.Builder(
            name = "Lightbulb32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7f, 12f)
                arcToRelative(9f, 9f, 0f, true, true, 15.1f, 6.62f)
                arcToRelative(4.1f, 4.1f, 0f, false, false, -1.29f, 2.14f)
                lineTo(20.14f, 24f)
                horizontalLineToRelative(-8.28f)
                lineToRelative(-0.67f, -3.24f)
                arcToRelative(4.1f, 4.1f, 0f, false, false, -1.3f, -2.14f)
                arcTo(8.97f, 8.97f, 0f, false, true, 7f, 12f)
                close()
                moveToRelative(5.07f, 13f)
                horizontalLineToRelative(7.86f)
                lineToRelative(-0.42f, 2.01f)
                arcTo(2.5f, 2.5f, 0f, false, true, 17.06f, 29f)
                horizontalLineToRelative(-2.12f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.45f, -1.99f)
                lineTo(12.07f, 25f)
                close()
                moveTo(16f, 2f)
                arcToRelative(10f, 10f, 0f, false, false, -6.78f, 17.35f)
                curveToRelative(0.5f, 0.46f, 0.87f, 1.01f, 1f, 1.62f)
                lineToRelative(1.3f, 6.24f)
                arcTo(3.5f, 3.5f, 0f, false, false, 14.93f, 30f)
                horizontalLineToRelative(2.12f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 3.43f, -2.79f)
                lineToRelative(1.3f, -6.24f)
                curveToRelative(0.12f, -0.6f, 0.5f, -1.16f, 1f, -1.62f)
                arcTo(10f, 10f, 0f, false, false, 16f, 2f)
                close()
            }
        }.build()
        return _Lightbulb32!!
    }

@Suppress("ObjectPropertyName")
private var _Lightbulb32: ImageVector? = null
