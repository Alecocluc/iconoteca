package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowShuffle28: ImageVector
    get() {
        if (_ArrowShuffle28 != null) {
            return _ArrowShuffle28!!
        }
        _ArrowShuffle28 = ImageVector.Builder(
            name = "ArrowShuffle28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21.7f, 5.3f)
                arcToRelative(1f, 1f, 0f, true, false, -1.4f, 1.4f)
                lineTo(21.6f, 8f)
                curveToRelative(-4.56f, 0.16f, -7.06f, 2.86f, -9.27f, 5.26f)
                lineToRelative(-0.06f, 0.06f)
                curveTo(9.94f, 15.84f, 7.9f, 18f, 4f, 18f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                curveToRelative(4.81f, 0f, 7.4f, -2.79f, 9.67f, -5.26f)
                lineToRelative(0.06f, -0.06f)
                curveToRelative(2.25f, -2.42f, 4.22f, -4.52f, 7.85f, -4.67f)
                lineToRelative(-1.29f, 1.28f)
                arcToRelative(1f, 1f, 0f, false, false, 1.42f, 1.42f)
                lineToRelative(3f, -3f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -1.42f)
                lineToRelative(-3f, -3f)
                close()
                moveTo(4f, 8f)
                curveToRelative(3.88f, 0f, 6.31f, 1.81f, 8.3f, 3.81f)
                lineToRelative(-0.66f, 0.72f)
                lineToRelative(-0.1f, 0.11f)
                lineToRelative(-0.6f, 0.64f)
                curveTo(9.08f, 11.4f, 7.14f, 10f, 4f, 10f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                close()
                moveToRelative(17.6f, 12f)
                curveToRelative(-3.65f, -0.13f, -5.98f, -1.89f, -7.9f, -3.81f)
                lineToRelative(0.66f, -0.72f)
                lineToRelative(0.1f, -0.11f)
                lineToRelative(0.6f, -0.64f)
                curveToRelative(1.77f, 1.78f, 3.62f, 3.15f, 6.52f, 3.27f)
                lineToRelative(-1.29f, -1.28f)
                arcToRelative(1f, 1f, 0f, false, true, 1.42f, -1.42f)
                lineToRelative(3f, 3f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 1.42f)
                lineToRelative(-3f, 3f)
                arcToRelative(1f, 1f, 0f, false, true, -1.42f, -1.42f)
                lineToRelative(1.3f, -1.3f)
                close()
            }
        }.build()
        return _ArrowShuffle28!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowShuffle28: ImageVector? = null
