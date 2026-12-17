package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowShuffle28: ImageVector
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
                moveTo(21.78f, 5.72f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, 1.06f)
                lineToRelative(1.72f, 1.72f)
                horizontalLineToRelative(-0.19f)
                curveToRelative(-4.68f, 0f, -7.31f, 2.56f, -9.73f, 4.92f)
                lineToRelative(-0.04f, 0.04f)
                curveTo(10.03f, 15.85f, 7.79f, 18f, 3.75f, 18f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                curveToRelative(4.68f, 0f, 7.31f, -2.56f, 9.73f, -4.92f)
                lineToRelative(0.04f, -0.04f)
                curveToRelative(2.45f, -2.39f, 4.69f, -4.54f, 8.73f, -4.54f)
                horizontalLineToRelative(0.19f)
                lineToRelative(-1.72f, 1.72f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.06f, 1.06f)
                lineToRelative(3f, -3f)
                curveToRelative(0.3f, -0.3f, 0.3f, -0.77f, 0f, -1.06f)
                lineToRelative(-3f, -3f)
                close()
                moveTo(3.75f, 8.5f)
                curveToRelative(3.92f, 0f, 6.4f, 1.8f, 8.52f, 3.76f)
                lineToRelative(-0.4f, 0.4f)
                lineToRelative(-0.1f, 0.09f)
                lineToRelative(-0.57f, 0.56f)
                curveTo(9.19f, 11.46f, 7.08f, 10f, 3.75f, 10f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                close()
                moveToRelative(18.5f, 11f)
                curveToRelative(-3.92f, 0f, -6.4f, -1.8f, -8.52f, -3.76f)
                lineToRelative(0.4f, -0.4f)
                lineToRelative(0.1f, -0.09f)
                lineToRelative(0.57f, -0.56f)
                curveToRelative(2.01f, 1.85f, 4.12f, 3.31f, 7.45f, 3.31f)
                horizontalLineToRelative(0.19f)
                lineToRelative(-1.72f, -1.72f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 1.06f, -1.06f)
                lineToRelative(3f, 3f)
                curveToRelative(0.3f, 0.3f, 0.3f, 0.77f, 0f, 1.06f)
                lineToRelative(-3f, 3f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.06f, -1.06f)
                lineToRelative(1.72f, -1.72f)
                horizontalLineToRelative(-0.19f)
                close()
            }
        }.build()
        return _ArrowShuffle28!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowShuffle28: ImageVector? = null
