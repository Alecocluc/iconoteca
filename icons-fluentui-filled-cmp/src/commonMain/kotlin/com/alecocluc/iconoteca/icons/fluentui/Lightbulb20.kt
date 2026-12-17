package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Lightbulb20: ImageVector
    get() {
        if (_Lightbulb20 != null) {
            return _Lightbulb20!!
        }
        _Lightbulb20 = ImageVector.Builder(
            name = "Lightbulb20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(13.07f, 15f)
                lineToRelative(-0.38f, 1.6f)
                arcToRelative(1.84f, 1.84f, 0f, false, true, -1.67f, 1.4f)
                horizontalLineTo(9.13f)
                curveToRelative(-0.82f, 0f, -1.54f, -0.52f, -1.78f, -1.26f)
                lineToRelative(-0.04f, -0.14f)
                lineToRelative(-0.38f, -1.6f)
                horizontalLineToRelative(6.14f)
                close()
                moveTo(10f, 2f)
                curveToRelative(3.31f, 0f, 6f, 2.6f, 6f, 5.8f)
                curveToRelative(0f, 1.68f, -0.75f, 3.22f, -2.2f, 4.6f)
                arcToRelative(0.6f, 0.6f, 0f, false, false, -0.15f, 0.2f)
                lineToRelative(-0.02f, 0.09f)
                lineTo(13.3f, 14f)
                horizontalLineTo(6.7f)
                lineToRelative(-0.31f, -1.31f)
                arcToRelative(0.6f, 0.6f, 0f, false, false, -0.17f, -0.3f)
                arcTo(6.32f, 6.32f, 0f, false, true, 4f, 8.04f)
                lineTo(4f, 7.8f)
                verticalLineToRelative(-0.2f)
                arcTo(5.91f, 5.91f, 0f, false, true, 10f, 2f)
                close()
            }
        }.build()
        return _Lightbulb20!!
    }

@Suppress("ObjectPropertyName")
private var _Lightbulb20: ImageVector? = null
