package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Lightbulb28: ImageVector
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
                moveTo(14f, 2f)
                arcToRelative(9f, 9f, 0f, false, false, -5.8f, 15.89f)
                curveToRelative(0.41f, 0.34f, 0.69f, 0.74f, 0.79f, 1.16f)
                lineToRelative(0.35f, 1.45f)
                horizontalLineToRelative(9.32f)
                lineToRelative(0.35f, -1.45f)
                curveToRelative(0.1f, -0.42f, 0.38f, -0.82f, 0.78f, -1.16f)
                arcTo(9f, 9f, 0f, false, false, 14f, 2f)
                close()
                moveToRelative(4.3f, 20f)
                horizontalLineTo(9.7f)
                lineToRelative(0.36f, 1.5f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, 3.16f, 2.5f)
                horizontalLineToRelative(1.56f)
                curveToRelative(1.5f, 0f, 2.8f, -1.03f, 3.16f, -2.5f)
                lineToRelative(0.36f, -1.5f)
                close()
            }
        }.build()
        return _Lightbulb28!!
    }

@Suppress("ObjectPropertyName")
private var _Lightbulb28: ImageVector? = null
