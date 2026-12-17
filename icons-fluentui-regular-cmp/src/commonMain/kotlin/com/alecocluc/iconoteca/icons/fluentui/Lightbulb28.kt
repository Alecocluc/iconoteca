package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Lightbulb28: ImageVector
    get() {
        if (_Lightbulb28 != null) {
            return _Lightbulb28!!
        }
        _Lightbulb28 = ImageVector.Builder(
            name = "Lightbulb28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.5f, 11f)
                arcToRelative(7.5f, 7.5f, 0f, true, true, 12.32f, 5.74f)
                arcToRelative(3.73f, 3.73f, 0f, false, false, -1.27f, 1.96f)
                lineToRelative(-0.31f, 1.3f)
                horizontalLineToRelative(-6.48f)
                lineToRelative(-0.31f, -1.3f)
                curveToRelative(-0.2f, -0.82f, -0.7f, -1.48f, -1.28f, -1.96f)
                arcTo(7.48f, 7.48f, 0f, false, true, 6.5f, 11f)
                close()
                moveToRelative(4.62f, 10.5f)
                horizontalLineToRelative(5.76f)
                lineToRelative(-0.4f, 1.66f)
                curveToRelative(-0.19f, 0.78f, -0.9f, 1.34f, -1.7f, 1.34f)
                horizontalLineToRelative(-1.56f)
                curveToRelative(-0.8f, 0f, -1.51f, -0.56f, -1.7f, -1.34f)
                lineToRelative(-0.4f, -1.66f)
                close()
                moveTo(14f, 2f)
                arcToRelative(9f, 9f, 0f, false, false, -5.8f, 15.89f)
                curveToRelative(0.41f, 0.34f, 0.69f, 0.74f, 0.79f, 1.16f)
                lineToRelative(1.07f, 4.46f)
                arcTo(3.25f, 3.25f, 0f, false, false, 13.22f, 26f)
                horizontalLineToRelative(1.56f)
                curveToRelative(1.5f, 0f, 2.8f, -1.03f, 3.16f, -2.5f)
                lineTo(19f, 19.06f)
                curveToRelative(0.1f, -0.42f, 0.38f, -0.82f, 0.78f, -1.16f)
                arcTo(9f, 9f, 0f, false, false, 14f, 2f)
                close()
            }
        }.build()
        return _Lightbulb28!!
    }

@Suppress("ObjectPropertyName")
private var _Lightbulb28: ImageVector? = null
