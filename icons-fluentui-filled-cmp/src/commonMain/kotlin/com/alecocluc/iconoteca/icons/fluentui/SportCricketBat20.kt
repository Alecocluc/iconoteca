package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.SportCricketBat20: ImageVector
    get() {
        if (_SportCricketBat20 != null) {
            return _SportCricketBat20!!
        }
        _SportCricketBat20 = ImageVector.Builder(
            name = "SportCricketBat20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.23f, 7.94f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -0.23f, 0.8f)
                verticalLineToRelative(1.38f)
                lineToRelative(-0.01f, 0.2f)
                arcToRelative(2f, 2f, 0f, false, true, -0.58f, 1.22f)
                lineToRelative(-5.88f, 5.88f)
                arcToRelative(2f, 2f, 0f, false, true, -2.82f, 0f)
                lineTo(2.59f, 15.3f)
                arcToRelative(2f, 2f, 0f, false, true, 0f, -2.83f)
                lineToRelative(5.88f, -5.88f)
                arcTo(2f, 2f, 0f, false, true, 9.88f, 6f)
                horizontalLineToRelative(1.37f)
                curveToRelative(0.29f, 0f, 0.57f, -0.09f, 0.8f, -0.24f)
                lineToRelative(2.18f, 2.18f)
                close()
                moveToRelative(1.2f, -5.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 2.12f, 2.12f)
                lineTo(14.91f, 7.2f)
                lineToRelative(-2.12f, -2.12f)
                lineToRelative(2.64f, -2.64f)
                close()
            }
        }.build()
        return _SportCricketBat20!!
    }

@Suppress("ObjectPropertyName")
private var _SportCricketBat20: ImageVector? = null
