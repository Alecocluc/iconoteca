package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowCircleDown48: ImageVector
    get() {
        if (_ArrowCircleDown48 != null) {
            return _ArrowCircleDown48!!
        }
        _ArrowCircleDown48 = ImageVector.Builder(
            name = "ArrowCircleDown48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15.37f, 23.87f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 1.76f, 0f)
                lineToRelative(5.62f, 5.61f)
                verticalLineTo(15.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 2.5f, 0f)
                verticalLineToRelative(14.23f)
                lineToRelative(5.62f, -5.61f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 1.76f, 1.76f)
                lineToRelative(-7.75f, 7.75f)
                curveToRelative(-0.48f, 0.5f, -1.28f, 0.5f, -1.76f, 0f)
                lineToRelative(-7.75f, -7.75f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 0f, -1.76f)
                close()
                moveTo(4f, 24f)
                arcToRelative(20f, 20f, 0f, true, true, 40f, 0f)
                arcToRelative(20f, 20f, 0f, false, true, -40f, 0f)
                close()
                moveTo(24f, 6.5f)
                arcToRelative(17.5f, 17.5f, 0f, true, false, 0f, 35f)
                arcToRelative(17.5f, 17.5f, 0f, false, false, 0f, -35f)
                close()
            }
        }.build()
        return _ArrowCircleDown48!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowCircleDown48: ImageVector? = null
