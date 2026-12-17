package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowShuffle48: ImageVector
    get() {
        if (_ArrowShuffle48 != null) {
            return _ArrowShuffle48!!
        }
        _ArrowShuffle48 = ImageVector.Builder(
            name = "ArrowShuffle48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(38.13f, 8.87f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -1.76f, 1.76f)
                lineTo(39.73f, 14f)
                horizontalLineToRelative(-0.98f)
                curveToRelative(-8.39f, 0f, -13.15f, 4.7f, -17.55f, 9.03f)
                lineToRelative(-0.08f, 0.08f)
                curveToRelative(-4.46f, 4.4f, -8.56f, 8.39f, -15.87f, 8.39f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, 2.5f)
                curveToRelative(8.39f, 0f, 13.15f, -4.7f, 17.55f, -9.03f)
                lineToRelative(0.08f, -0.08f)
                curveToRelative(4.46f, -4.4f, 8.56f, -8.39f, 15.87f, -8.39f)
                horizontalLineToRelative(0.98f)
                lineToRelative(-3.36f, 3.37f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 1.76f, 1.76f)
                lineToRelative(5.5f, -5.5f)
                curveToRelative(0.5f, -0.48f, 0.5f, -1.28f, 0f, -1.76f)
                lineToRelative(-5.5f, -5.5f)
                close()
                moveTo(5.25f, 14f)
                curveToRelative(7f, 0f, 11.47f, 3.26f, 15.3f, 6.86f)
                lineToRelative(-0.64f, 0.64f)
                lineToRelative(-0.2f, 0.19f)
                lineToRelative(-0.94f, 0.93f)
                curveToRelative(-3.66f, -3.41f, -7.5f, -6.12f, -13.52f, -6.12f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, -2.5f)
                close()
                moveToRelative(33.5f, 20f)
                curveToRelative(-7f, 0f, -11.47f, -3.26f, -15.3f, -6.86f)
                lineToRelative(0.64f, -0.64f)
                lineToRelative(0.2f, -0.19f)
                lineToRelative(0.94f, -0.93f)
                curveToRelative(3.66f, 3.41f, 7.5f, 6.12f, 13.52f, 6.12f)
                horizontalLineToRelative(0.98f)
                lineToRelative(-3.36f, -3.37f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 1.76f, -1.76f)
                lineToRelative(5.5f, 5.5f)
                curveToRelative(0.5f, 0.48f, 0.5f, 1.28f, 0f, 1.76f)
                lineToRelative(-5.5f, 5.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -1.76f, -1.76f)
                lineTo(39.73f, 34f)
                horizontalLineToRelative(-0.98f)
                close()
            }
        }.build()
        return _ArrowShuffle48!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowShuffle48: ImageVector? = null
