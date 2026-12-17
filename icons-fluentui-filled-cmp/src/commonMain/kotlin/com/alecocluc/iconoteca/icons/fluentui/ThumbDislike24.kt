package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ThumbDislike24: ImageVector
    get() {
        if (_ThumbDislike24 != null) {
            return _ThumbDislike24!!
        }
        _ThumbDislike24 = ImageVector.Builder(
            name = "ThumbDislike24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15.06f, 14.18f)
                curveToRelative(0.46f, 1.43f, 0.69f, 2.68f, 0.69f, 3.76f)
                curveToRelative(0f, 2.4f, -0.94f, 4.24f, -2.5f, 4.24f)
                curveToRelative(-0.8f, 0f, -1.08f, -0.45f, -1.38f, -1.54f)
                lineToRelative(-0.27f, -1.02f)
                arcToRelative(264.6f, 264.6f, 0f, false, false, -0.56f, -1.9f)
                lineToRelative(-2.87f, -4.49f)
                arcToRelative(5.88f, 5.88f, 0f, false, false, -2.85f, -2.32f)
                lineToRelative(-1.26f, -0.48f)
                arcToRelative(1.75f, 1.75f, 0f, false, true, -1.09f, -1.97f)
                lineToRelative(0.69f, -3.54f)
                curveToRelative(0.16f, -0.86f, 0.82f, -1.55f, 1.67f, -1.76f)
                lineToRelative(8.25f, -2.02f)
                arcToRelative(4.75f, 4.75f, 0f, false, true, 5.73f, 3.44f)
                lineToRelative(1.58f, 6.17f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, -2.67f, 3.43f)
                horizontalLineToRelative(-3.16f)
                close()
            }
        }.build()
        return _ThumbDislike24!!
    }

@Suppress("ObjectPropertyName")
private var _ThumbDislike24: ImageVector? = null
