package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.SportCricketBat16: ImageVector
    get() {
        if (_SportCricketBat16 != null) {
            return _SportCricketBat16!!
        }
        _SportCricketBat16 = ImageVector.Builder(
            name = "SportCricketBat16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.23f, 6.94f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -0.23f, 0.8f)
                verticalLineTo(8.68f)
                curveToRelative(-0.04f, 0.34f, -0.18f, 0.67f, -0.4f, 0.94f)
                lineToRelative(-0.11f, 0.12f)
                lineToRelative(-4.73f, 4.74f)
                curveToRelative(-0.69f, 0.68f, -1.8f, 0.68f, -2.48f, 0f)
                lineToRelative(-1.77f, -1.77f)
                arcToRelative(1.75f, 1.75f, 0f, false, true, 0f, -2.47f)
                lineTo(6.25f, 5.5f)
                curveToRelative(0.32f, -0.33f, 0.77f, -0.51f, 1.23f, -0.51f)
                horizontalLineToRelative(0.77f)
                curveToRelative(0.29f, 0f, 0.57f, -0.09f, 0.8f, -0.24f)
                lineToRelative(2.18f, 2.18f)
                close()
                moveToRelative(1.32f, -5.6f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 2f, 0.1f)
                lineToRelative(0.1f, 0.11f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, 1.9f)
                lineToRelative(-0.1f, 0.11f)
                lineToRelative(-2.64f, 2.64f)
                lineToRelative(-2.12f, -2.12f)
                lineToRelative(2.64f, -2.64f)
                lineToRelative(0.12f, -0.1f)
                close()
            }
        }.build()
        return _SportCricketBat16!!
    }

@Suppress("ObjectPropertyName")
private var _SportCricketBat16: ImageVector? = null
