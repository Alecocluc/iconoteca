package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowOutlineUpRight48: ImageVector
    get() {
        if (_ArrowOutlineUpRight48 != null) {
            return _ArrowOutlineUpRight48!!
        }
        _ArrowOutlineUpRight48 = ImageVector.Builder(
            name = "ArrowOutlineUpRight48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(38.15f, 4.04f)
                arcToRelative(5.25f, 5.25f, 0f, false, true, 5.82f, 5.81f)
                lineTo(41.3f, 33.24f)
                arcToRelative(4.25f, 4.25f, 0f, false, true, -7.2f, 2.55f)
                lineTo(31.27f, 33f)
                lineToRelative(-9.46f, 9.47f)
                arcToRelative(5.25f, 5.25f, 0f, false, true, -7.43f, 0f)
                lineTo(5.54f, 33.6f)
                arcToRelative(5.25f, 5.25f, 0f, false, true, 0f, -7.42f)
                lineTo(15f, 16.74f)
                lineToRelative(-2.75f, -2.75f)
                arcToRelative(4.25f, 4.25f, 0f, false, true, 2.52f, -7.23f)
                lineToRelative(23.39f, -2.72f)
                close()
                moveToRelative(3.33f, 5.53f)
                arcToRelative(2.75f, 2.75f, 0f, false, false, -3.05f, -3.04f)
                lineTo(15.05f, 9.25f)
                arcTo(1.75f, 1.75f, 0f, false, false, 14f, 12.22f)
                lineToRelative(3.64f, 3.64f)
                curveToRelative(0.48f, 0.48f, 0.48f, 1.28f, 0f, 1.76f)
                lineTo(7.3f, 27.96f)
                arcToRelative(2.75f, 2.75f, 0f, false, false, 0f, 3.89f)
                lineToRelative(8.83f, 8.84f)
                arcToRelative(2.75f, 2.75f, 0f, false, false, 3.9f, 0f)
                lineToRelative(10.33f, -10.33f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 1.76f, 0f)
                lineTo(35.86f, 34f)
                curveToRelative(1.04f, 1.02f, 2.8f, 0.4f, 2.96f, -1.05f)
                lineToRelative(2.66f, -23.4f)
                close()
            }
        }.build()
        return _ArrowOutlineUpRight48!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowOutlineUpRight48: ImageVector? = null
