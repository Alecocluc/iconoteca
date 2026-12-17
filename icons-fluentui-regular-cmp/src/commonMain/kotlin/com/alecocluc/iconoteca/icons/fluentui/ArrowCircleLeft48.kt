package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowCircleLeft48: ImageVector
    get() {
        if (_ArrowCircleLeft48 != null) {
            return _ArrowCircleLeft48!!
        }
        _ArrowCircleLeft48 = ImageVector.Builder(
            name = "ArrowCircleLeft48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(24.13f, 32.63f)
                curveToRelative(0.5f, -0.48f, 0.5f, -1.28f, 0f, -1.76f)
                lineToRelative(-5.61f, -5.62f)
                horizontalLineToRelative(14.23f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, -2.5f)
                horizontalLineTo(18.52f)
                lineToRelative(5.61f, -5.62f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -1.76f, -1.76f)
                lineToRelative(-7.75f, 7.75f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 0f, 1.76f)
                lineToRelative(7.75f, 7.75f)
                curveToRelative(0.48f, 0.5f, 1.28f, 0.5f, 1.76f, 0f)
                close()
                moveTo(24f, 44f)
                arcToRelative(20f, 20f, 0f, true, false, 0f, -40f)
                arcToRelative(20f, 20f, 0f, false, false, 0f, 40f)
                close()
                moveToRelative(17.5f, -20f)
                arcToRelative(17.5f, 17.5f, 0f, true, true, -35f, 0f)
                arcToRelative(17.5f, 17.5f, 0f, false, true, 35f, 0f)
                close()
            }
        }.build()
        return _ArrowCircleLeft48!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowCircleLeft48: ImageVector? = null
