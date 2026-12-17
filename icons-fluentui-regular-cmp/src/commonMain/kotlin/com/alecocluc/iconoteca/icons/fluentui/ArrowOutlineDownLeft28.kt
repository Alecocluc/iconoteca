package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowOutlineDownLeft28: ImageVector
    get() {
        if (_ArrowOutlineDownLeft28 != null) {
            return _ArrowOutlineDownLeft28!!
        }
        _ArrowOutlineDownLeft28 = ImageVector.Builder(
            name = "ArrowOutlineDownLeft28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15.36f, 2.66f)
                curveToRelative(0.88f, -0.88f, 2.3f, -0.88f, 3.18f, 0f)
                lineToRelative(6.8f, 6.8f)
                curveToRelative(0.88f, 0.88f, 0.88f, 2.3f, 0f, 3.18f)
                lineToRelative(-6.6f, 6.6f)
                lineToRelative(1.6f, 1.6f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, -1.39f, 3.83f)
                lineTo(4.45f, 26f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, -2.44f, -2.44f)
                lineToRelative(1.32f, -14.5f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, 3.83f, -1.39f)
                lineToRelative(1.6f, 1.6f)
                lineToRelative(6.6f, -6.6f)
                close()
                moveToRelative(2.12f, 1.06f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.06f, 0f)
                lineTo(9.3f, 10.85f)
                curveToRelative(-0.3f, 0.3f, -0.77f, 0.3f, -1.06f, 0f)
                lineTo(6.1f, 8.72f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.28f, 0.47f)
                lineTo(3.5f, 23.69f)
                curveToRelative(-0.04f, 0.46f, 0.35f, 0.85f, 0.82f, 0.8f)
                lineToRelative(14.5f, -1.31f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.46f, -1.28f)
                lineToRelative(-2.13f, -2.13f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.06f)
                lineToRelative(7.13f, -7.13f)
                curveToRelative(0.3f, -0.3f, 0.3f, -0.77f, 0f, -1.06f)
                lineToRelative(-6.8f, -6.8f)
                close()
            }
        }.build()
        return _ArrowOutlineDownLeft28!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowOutlineDownLeft28: ImageVector? = null
