package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Maze: ImageVector
    get() {
        if (_Maze != null) {
            return _Maze!!
        }
        _Maze = ImageVector.Builder(
            name = "Maze",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(1.126f, 16.547f)
                curveToRelative(-1.5013f, -1.4881f, -1.5013f, -3.9009f, 0f, -5.389f)
                lineToRelative(4.0778f, -4.042f)
                curveToRelative(1.2692f, -1.258f, 3.205f, -1.4525f, 4.6803f, -0.5836f)
                curveToRelative(0.4564f, 0.2687f, 0.4524f, 0.8852f, 0.077f, 1.2573f)
                curveToRelative(-0.3753f, 0.372f, -0.988f, 0.34f, -1.4975f, 0.1923f)
                curveToRelative(-0.6524f, -0.1891f, -1.386f, -0.0287f, -1.9006f, 0.4813f)
                lineToRelative(-4.0777f, 4.0419f)
                arcToRelative(1.8935f, 1.8935f, 0f, false, false, 0f, 2.6945f)
                curveToRelative(0.7506f, 0.744f, 1.9678f, 0.744f, 2.7184f, 0f)
                lineToRelative(8.1555f, -8.0836f)
                curveToRelative(1.5014f, -1.4882f, 3.9355f, -1.4882f, 5.437f, 0f)
                lineToRelative(4.0778f, 4.0418f)
                curveToRelative(1.5013f, 1.4881f, 1.5013f, 3.901f, 0f, 5.389f)
                curveToRelative(-1.5014f, 1.4882f, -3.9356f, 1.4882f, -5.437f, 0f)
                lineToRelative(-1.3593f, -1.3472f)
                lineToRelative(-1.699f, 1.684f)
                curveToRelative(-1.2692f, 1.258f, -3.205f, 1.4526f, -4.6804f, 0.5837f)
                curveToRelative(-0.4563f, -0.2687f, -0.4523f, -0.8852f, -0.077f, -1.2573f)
                curveToRelative(0.3754f, -0.372f, 0.988f, -0.34f, 1.4975f, -0.1923f)
                curveToRelative(0.6524f, 0.1892f, 1.386f, 0.0287f, 1.9006f, -0.4813f)
                lineToRelative(1.7476f, -1.7322f)
                curveToRelative(0.724f, -0.7175f, 1.8975f, -0.7175f, 2.6214f, 0f)
                lineToRelative(1.4078f, 1.3954f)
                curveToRelative(0.7507f, 0.744f, 1.9678f, 0.744f, 2.7186f, 0f)
                arcToRelative(1.8936f, 1.8936f, 0f, false, false, 0f, -2.6945f)
                lineToRelative(-4.0779f, -4.0419f)
                curveToRelative(-0.7507f, -0.744f, -1.9678f, -0.744f, -2.7185f, 0f)
                lineTo(6.563f, 16.5471f)
                curveToRelative(-1.5014f, 1.4882f, -3.9356f, 1.4881f, -5.437f, 0f)
            }
        }.build()
        return _Maze!!
    }

@Suppress("ObjectPropertyName")
private var _Maze: ImageVector? = null
