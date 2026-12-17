package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowShuffle48: ImageVector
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
                moveTo(38.06f, 8.94f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -2.12f, 2.12f)
                lineTo(38.88f, 14f)
                horizontalLineToRelative(-0.38f)
                curveToRelative(-8.5f, 0f, -13.2f, 4.63f, -17.47f, 8.85f)
                lineToRelative(-0.08f, 0.08f)
                curveTo(16.62f, 27.2f, 12.7f, 31f, 5.5f, 31f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, 3f)
                curveToRelative(8.5f, 0f, 13.2f, -4.63f, 17.47f, -8.85f)
                lineToRelative(0.08f, -0.08f)
                curveTo(27.38f, 20.8f, 31.3f, 17f, 38.5f, 17f)
                horizontalLineToRelative(0.38f)
                lineToRelative(-2.94f, 2.94f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 2.12f, 2.12f)
                lineToRelative(5.5f, -5.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, -2.12f)
                lineToRelative(-5.5f, -5.5f)
                close()
                moveTo(5.5f, 14f)
                curveToRelative(6.93f, 0f, 11.34f, 3.09f, 15.05f, 6.52f)
                lineToRelative(-0.83f, 0.81f)
                lineToRelative(-0.18f, 0.18f)
                lineToRelative(-1.14f, 1.11f)
                curveTo(14.95f, 19.45f, 11.28f, 17f, 5.5f, 17f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, -3f)
                close()
                moveToRelative(33f, 20f)
                curveToRelative(-6.93f, 0f, -11.34f, -3.09f, -15.05f, -6.52f)
                lineToRelative(0.83f, -0.81f)
                lineToRelative(0.18f, -0.18f)
                lineToRelative(1.14f, -1.11f)
                curveTo(29.05f, 28.55f, 32.72f, 31f, 38.5f, 31f)
                horizontalLineToRelative(0.38f)
                lineToRelative(-2.94f, -2.94f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 2.12f, -2.12f)
                lineToRelative(5.5f, 5.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, 2.12f)
                lineToRelative(-5.5f, 5.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -2.12f, -2.12f)
                lineTo(38.88f, 34f)
                horizontalLineToRelative(-0.38f)
                close()
            }
        }.build()
        return _ArrowShuffle48!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowShuffle48: ImageVector? = null
