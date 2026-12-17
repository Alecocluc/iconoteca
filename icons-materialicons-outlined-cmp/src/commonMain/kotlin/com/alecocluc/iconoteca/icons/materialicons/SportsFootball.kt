package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.SportsFootball: ImageVector
    get() {
        if (_SportsFootball != null) {
            return _SportsFootball!!
        }
        _SportsFootball = ImageVector.Builder(
            name = "SportsFootball",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20.31f, 3.69f)
                curveToRelative(-0.32f, -0.33f, -1.94f, -0.69f, -4.05f, -0.69f)
                curveToRelative(-3.03f, 0f, -7.09f, 0.75f, -9.8f, 3.46f)
                curveToRelative(-4.59f, 4.59f, -3.56f, 13.06f, -2.77f, 13.85f)
                curveToRelative(0.32f, 0.33f, 1.94f, 0.69f, 4.05f, 0.69f)
                curveToRelative(3.03f, 0f, 7.09f, -0.75f, 9.8f, -3.46f)
                curveToRelative(4.59f, -4.59f, 3.56f, -13.06f, 2.77f, -13.85f)
                close()
                moveTo(7.74f, 19f)
                curveToRelative(-1.14f, 0f, -2.02f, -0.12f, -2.53f, -0.23f)
                curveToRelative(-0.18f, -0.79f, -0.3f, -2.21f, -0.17f, -3.83f)
                lineToRelative(4.01f, 4.01f)
                curveToRelative(-0.52f, 0.04f, -0.97f, 0.05f, -1.31f, 0.05f)
                close()
                moveToRelative(8.39f, -2.87f)
                curveToRelative(-1.33f, 1.33f, -3.06f, 2.05f, -4.66f, 2.44f)
                lineToRelative(-6.04f, -6.04f)
                curveToRelative(0.42f, -1.68f, 1.16f, -3.37f, 2.45f, -4.65f)
                curveToRelative(1.32f, -1.32f, 3.05f, -2.04f, 4.64f, -2.43f)
                lineToRelative(6.05f, 6.05f)
                curveToRelative(-0.42f, 1.67f, -1.17f, 3.35f, -2.44f, 4.63f)
                close()
                moveToRelative(2.83f, -7.04f)
                lineToRelative(-4.03f, -4.03f)
                curveToRelative(0.52f, -0.05f, 0.98f, -0.06f, 1.33f, -0.06f)
                curveToRelative(1.14f, 0f, 2.02f, 0.12f, 2.53f, 0.23f)
                curveToRelative(0.18f, 0.79f, 0.3f, 2.22f, 0.17f, 3.86f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(8.5f, 14.1f)
                lineToRelative(5.6f, -5.6f)
                lineToRelative(1.4f, 1.4f)
                lineToRelative(-5.6f, 5.6f)
                close()
            }
        }.build()
        return _SportsFootball!!
    }

@Suppress("ObjectPropertyName")
private var _SportsFootball: ImageVector? = null
