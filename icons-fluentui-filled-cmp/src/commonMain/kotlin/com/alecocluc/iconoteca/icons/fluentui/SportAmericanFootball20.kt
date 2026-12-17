package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.SportAmericanFootball20: ImageVector
    get() {
        if (_SportAmericanFootball20 != null) {
            return _SportAmericanFootball20!!
        }
        _SportAmericanFootball20 = ImageVector.Builder(
            name = "SportAmericanFootball20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.94f, 2.64f)
                arcTo(11.63f, 11.63f, 0f, false, false, 2.6f, 10.9f)
                lineToRelative(6.6f, 6.6f)
                arcToRelative(10.9f, 10.9f, 0f, false, false, 6.08f, -4.08f)
                arcToRelative(13.32f, 13.32f, 0f, false, false, 2.07f, -4.35f)
                lineToRelative(-6.42f, -6.43f)
                close()
                moveToRelative(0.91f, 5.5f)
                curveToRelative(0.2f, 0.2f, 0.2f, 0.52f, 0f, 0.71f)
                lineToRelative(-3f, 3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, -0.7f)
                lineToRelative(3f, -3f)
                curveToRelative(0.2f, -0.2f, 0.5f, -0.2f, 0.7f, 0f)
                close()
                moveToRelative(5.8f, -0.2f)
                curveToRelative(0.26f, -1.3f, 0.36f, -2.56f, 0.35f, -3.71f)
                arcTo(2.25f, 2.25f, 0f, false, false, 15.7f, 2f)
                curveToRelative(-1.32f, 0.02f, -2.53f, 0.15f, -3.62f, 0.37f)
                lineToRelative(5.56f, 5.56f)
                close()
                moveToRelative(-9.6f, 9.81f)
                lineToRelative(-5.72f, -5.72f)
                arcTo(16.1f, 16.1f, 0f, false, false, 2f, 15.84f)
                curveToRelative(0.04f, 1.18f, 1f, 2.09f, 2.15f, 2.14f)
                curveToRelative(1.43f, 0.07f, 2.72f, -0.02f, 3.89f, -0.23f)
                close()
            }
        }.build()
        return _SportAmericanFootball20!!
    }

@Suppress("ObjectPropertyName")
private var _SportAmericanFootball20: ImageVector? = null
