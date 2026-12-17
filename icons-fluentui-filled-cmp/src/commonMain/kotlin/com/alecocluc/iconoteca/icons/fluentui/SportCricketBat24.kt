package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.SportCricketBat24: ImageVector
    get() {
        if (_SportCricketBat24 != null) {
            return _SportCricketBat24!!
        }
        _SportCricketBat24 = ImageVector.Builder(
            name = "SportCricketBat24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.03f, 10.09f)
                curveToRelative(-0.02f, 0.1f, -0.03f, 0.2f, -0.03f, 0.31f)
                verticalLineToRelative(1.32f)
                curveToRelative(0f, 0.6f, -0.23f, 1.17f, -0.66f, 1.6f)
                lineToRelative(-8.02f, 8.02f)
                curveToRelative(-0.88f, 0.88f, -2.3f, 0.88f, -3.18f, 0f)
                lineToRelative(-2.48f, -2.48f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, 0f, -3.18f)
                lineToRelative(8.03f, -8.02f)
                curveToRelative(0.42f, -0.42f, 0.99f, -0.66f, 1.59f, -0.66f)
                horizontalLineToRelative(1.31f)
                curveToRelative(0.1f, 0f, 0.22f, -0.01f, 0.32f, -0.03f)
                lineToRelative(3.12f, 3.12f)
                close()
                moveToRelative(2.11f, -7.7f)
                curveToRelative(0.69f, -0.56f, 1.7f, -0.52f, 2.34f, 0.12f)
                lineToRelative(0.12f, 0.13f)
                curveToRelative(0.53f, 0.65f, 0.53f, 1.57f, 0f, 2.21f)
                lineToRelative(-0.12f, 0.14f)
                lineToRelative(-3.71f, 3.71f)
                lineToRelative(-2.48f, -2.47f)
                lineToRelative(3.72f, -3.72f)
                lineToRelative(0.13f, -0.12f)
                close()
            }
        }.build()
        return _SportCricketBat24!!
    }

@Suppress("ObjectPropertyName")
private var _SportCricketBat24: ImageVector? = null
