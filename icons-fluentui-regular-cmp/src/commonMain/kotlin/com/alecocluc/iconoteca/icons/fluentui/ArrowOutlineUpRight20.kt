package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowOutlineUpRight20: ImageVector
    get() {
        if (_ArrowOutlineUpRight20 != null) {
            return _ArrowOutlineUpRight20!!
        }
        _ArrowOutlineUpRight20 = ImageVector.Builder(
            name = "ArrowOutlineUpRight20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17f, 3.56f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.56f, -0.56f)
                lineToRelative(-9.7f, 1.08f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.3f, 0.85f)
                lineToRelative(1.42f, 1.42f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 0.71f)
                lineToRelative(-4.71f, 4.72f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 0.7f)
                lineToRelative(4.37f, 4.37f)
                curveToRelative(0.2f, 0.2f, 0.5f, 0.2f, 0.7f, 0f)
                lineToRelative(4.72f, -4.71f)
                curveToRelative(0.2f, -0.2f, 0.51f, -0.2f, 0.7f, 0f)
                lineToRelative(1.43f, 1.42f)
                curveToRelative(0.3f, 0.3f, 0.8f, 0.12f, 0.85f, -0.3f)
                lineTo(17f, 3.56f)
                close()
                moveTo(16.33f, 2f)
                curveToRelative(0.96f, -0.1f, 1.77f, 0.7f, 1.66f, 1.66f)
                lineToRelative(-1.08f, 9.7f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -2.55f, 0.9f)
                lineTo(13.3f, 13.2f)
                lineToRelative(-4.36f, 4.36f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -2.12f, 0f)
                lineToRelative(-4.37f, -4.37f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, -2.12f)
                lineTo(6.8f, 6.7f)
                lineTo(5.74f, 5.64f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0.89f, -2.55f)
                lineTo(16.33f, 2f)
                close()
            }
        }.build()
        return _ArrowOutlineUpRight20!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowOutlineUpRight20: ImageVector? = null
