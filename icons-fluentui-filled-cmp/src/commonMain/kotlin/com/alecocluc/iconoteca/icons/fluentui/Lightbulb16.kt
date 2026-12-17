package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Lightbulb16: ImageVector
    get() {
        if (_Lightbulb16 != null) {
            return _Lightbulb16!!
        }
        _Lightbulb16 = ImageVector.Builder(
            name = "Lightbulb16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 2f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, -3.16f, 7.7f)
                curveToRelative(0.1f, 0.1f, 0.16f, 0.2f, 0.19f, 0.3f)
                lineToRelative(0.27f, 1f)
                horizontalLineToRelative(5.4f)
                lineToRelative(0.27f, -1f)
                curveToRelative(0.03f, -0.1f, 0.09f, -0.2f, 0.19f, -0.3f)
                arcTo(4.49f, 4.49f, 0f, false, false, 8f, 2f)
                close()
                moveToRelative(2.43f, 10f)
                horizontalLineTo(5.57f)
                lineToRelative(0.25f, 0.9f)
                curveToRelative(0.17f, 0.65f, 0.77f, 1.1f, 1.44f, 1.1f)
                horizontalLineToRelative(1.48f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 1.44f, -1.1f)
                lineToRelative(0.25f, -0.9f)
                close()
            }
        }.build()
        return _Lightbulb16!!
    }

@Suppress("ObjectPropertyName")
private var _Lightbulb16: ImageVector? = null
