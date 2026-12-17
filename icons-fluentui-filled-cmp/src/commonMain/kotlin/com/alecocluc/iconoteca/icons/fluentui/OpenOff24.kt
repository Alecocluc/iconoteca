package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.OpenOff24: ImageVector
    get() {
        if (_OpenOff24 != null) {
            return _OpenOff24!!
        }
        _OpenOff24 = ImageVector.Builder(
            name = "OpenOff24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.28f, 2.22f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, 1.06f)
                lineToRelative(1.26f, 1.26f)
                curveToRelative(-0.3f, 0.5f, -0.48f, 1.08f, -0.48f, 1.71f)
                verticalLineToRelative(11.5f)
                curveTo(3f, 19.55f, 4.46f, 21f, 6.25f, 21f)
                horizontalLineToRelative(11.5f)
                curveToRelative(0.63f, 0f, 1.21f, -0.18f, 1.7f, -0.48f)
                lineToRelative(1.27f, 1.26f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.06f, -1.06f)
                lineTo(3.28f, 2.22f)
                close()
                moveToRelative(14.65f, 16.77f)
                lineToRelative(-0.18f, 0.01f)
                horizontalLineTo(6.25f)
                curveTo(5.56f, 19f, 5f, 18.44f, 5f, 17.75f)
                verticalLineTo(6.25f)
                lineToRelative(0.01f, -0.18f)
                lineTo(17.93f, 19f)
                close()
                moveTo(13f, 9.83f)
                lineTo(14.17f, 11f)
                arcToRelative(1f, 1f, 0f, false, false, 0.54f, -0.28f)
                lineTo(19f, 6.4f)
                verticalLineTo(10f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                verticalLineTo(4f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineToRelative(-6f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(3.59f)
                lineToRelative(-4.3f, 4.3f)
                arcToRelative(1f, 1f, 0f, false, false, -0.28f, 0.53f)
                close()
                moveTo(21f, 17.82f)
                lineToRelative(-2f, -2f)
                verticalLineTo(14f)
                arcToRelative(1f, 1f, 0f, true, true, 2f, 0f)
                verticalLineToRelative(3.82f)
                close()
                moveTo(6.18f, 3f)
                lineToRelative(2f, 2f)
                horizontalLineTo(10f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineTo(6.18f)
                close()
            }
        }.build()
        return _OpenOff24!!
    }

@Suppress("ObjectPropertyName")
private var _OpenOff24: ImageVector? = null
