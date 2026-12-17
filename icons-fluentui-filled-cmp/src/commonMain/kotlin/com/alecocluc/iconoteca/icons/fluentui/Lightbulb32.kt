package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Lightbulb32: ImageVector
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
                moveTo(16f, 2f)
                arcToRelative(10f, 10f, 0f, false, false, -6.64f, 17.48f)
                curveToRelative(0.35f, 0.3f, 0.57f, 0.65f, 0.64f, 0.99f)
                lineToRelative(0.82f, 3.53f)
                horizontalLineToRelative(10.36f)
                lineToRelative(0.82f, -3.53f)
                curveToRelative(0.07f, -0.34f, 0.3f, -0.68f, 0.64f, -0.99f)
                arcTo(10f, 10f, 0f, false, false, 16f, 2f)
                close()
                moveToRelative(4.72f, 24f)
                horizontalLineToRelative(-9.44f)
                lineToRelative(0.3f, 1.29f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 3.4f, 2.71f)
                horizontalLineToRelative(2.03f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 3.41f, -2.71f)
                lineToRelative(0.3f, -1.29f)
                close()
            }
        }.build()
        return _Lightbulb32!!
    }

@Suppress("ObjectPropertyName")
private var _Lightbulb32: ImageVector? = null
