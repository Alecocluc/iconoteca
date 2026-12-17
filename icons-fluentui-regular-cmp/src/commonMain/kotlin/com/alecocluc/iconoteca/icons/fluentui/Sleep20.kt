package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Sleep20: ImageVector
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
                moveTo(11.59f, 2.61f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.59f, 0.55f)
                curveToRelative(0.4f, 3.58f, -0.5f, 6.1f, -1.85f, 7.75f)
                arcToRelative(6.94f, 6.94f, 0f, false, true, -4.69f, 2.6f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.37f, 0.78f)
                arcToRelative(7.96f, 7.96f, 0f, false, false, 6.4f, 3.21f)
                arcTo(7.5f, 7.5f, 0f, false, false, 18f, 10f)
                curveToRelative(0f, -3.72f, -2.9f, -6.78f, -6.4f, -7.39f)
                close()
                moveToRelative(-1.66f, 8.93f)
                curveToRelative(1.43f, -1.77f, 2.36f, -4.34f, 2.13f, -7.8f)
                arcTo(6.65f, 6.65f, 0f, false, true, 17f, 10f)
                arcToRelative(6.5f, 6.5f, 0f, false, true, -6.5f, 6.5f)
                arcToRelative(7.1f, 7.1f, 0f, false, true, -5.06f, -2.14f)
                arcToRelative(8.1f, 8.1f, 0f, false, false, 4.49f, -2.82f)
                close()
                moveTo(3.5f, 10f)
                curveTo(4.33f, 10f, 5f, 9.33f, 5f, 8.5f)
                verticalLineTo(4.89f)
                lineToRelative(3f, -0.75f)
                verticalLineToRelative(1.94f)
                arcTo(1.5f, 1.5f, 0f, true, false, 9f, 7.5f)
                verticalLineToRelative(-4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.62f, -0.49f)
                lineToRelative(-4f, 1f)
                arcTo(0.5f, 0.5f, 0f, false, false, 4f, 4.5f)
                verticalLineToRelative(2.58f)
                arcTo(1.5f, 1.5f, 0f, true, false, 3.5f, 10f)
                close()
            }
        }.build()
        return _Sleep20!!
    }

@Suppress("ObjectPropertyName")
private var _Sleep20: ImageVector? = null
