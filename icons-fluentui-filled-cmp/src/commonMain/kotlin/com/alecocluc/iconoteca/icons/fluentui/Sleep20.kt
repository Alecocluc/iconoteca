package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Sleep20: ImageVector
    get() {
        if (_Sleep20 != null) {
            return _Sleep20!!
        }
        _Sleep20 = ImageVector.Builder(
            name = "Sleep20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.16f, 2.74f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.43f, -0.13f)
                curveToRelative(3.5f, 0.6f, 6.4f, 3.67f, 6.4f, 7.4f)
                arcToRelative(7.5f, 7.5f, 0f, false, true, -7.5f, 7.5f)
                arcToRelative(7.96f, 7.96f, 0f, false, true, -6.4f, -3.22f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.37f, -0.79f)
                arcToRelative(6.94f, 6.94f, 0f, false, false, 4.69f, -2.59f)
                curveToRelative(1.34f, -1.65f, 2.24f, -4.17f, 1.85f, -7.75f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.16f, -0.42f)
                close()
                moveTo(3.5f, 10f)
                curveTo(4.33f, 10f, 5f, 9.33f, 5f, 8.5f)
                verticalLineTo(4.9f)
                lineToRelative(3f, -0.76f)
                verticalLineTo(6.1f)
                arcTo(1.5f, 1.5f, 0f, true, false, 9f, 7.5f)
                verticalLineToRelative(-4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.62f, -0.48f)
                lineToRelative(-4f, 1f)
                arcTo(0.5f, 0.5f, 0f, false, false, 4f, 4.5f)
                verticalLineToRelative(2.59f)
                arcTo(1.5f, 1.5f, 0f, true, false, 3.5f, 10f)
                close()
            }
        }.build()
        return _Sleep20!!
    }

@Suppress("ObjectPropertyName")
private var _Sleep20: ImageVector? = null
