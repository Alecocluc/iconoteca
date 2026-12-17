package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.WindowHeaderHorizontalOff20: ImageVector
    get() {
        if (_WindowHeaderHorizontalOff20 != null) {
            return _WindowHeaderHorizontalOff20!!
        }
        _WindowHeaderHorizontalOff20 = ImageVector.Builder(
            name = "WindowHeaderHorizontalOff20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.85f, 2.15f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.7f)
                lineTo(3.4f, 4.12f)
                curveTo(3.15f, 4.52f, 3f, 5f, 3f, 5.5f)
                verticalLineToRelative(9f)
                arcTo(2.5f, 2.5f, 0f, false, false, 5.5f, 17f)
                horizontalLineToRelative(9f)
                curveToRelative(0.5f, 0f, 0.98f, -0.15f, 1.38f, -0.41f)
                lineToRelative(1.27f, 1.26f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineToRelative(-15f, -15f)
                close()
                moveToRelative(11.9f, 13.32f)
                arcToRelative(1f, 1f, 0f, false, true, -0.25f, 0.03f)
                horizontalLineToRelative(-9f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineTo(7f)
                horizontalLineToRelative(1.8f)
                lineToRelative(8.46f, 8.47f)
                close()
                moveTo(15.5f, 7f)
                verticalLineToRelative(6.38f)
                lineToRelative(1.48f, 1.47f)
                lineToRelative(0.02f, -0.35f)
                verticalLineToRelative(-9f)
                arcTo(2.5f, 2.5f, 0f, false, false, 14.5f, 3f)
                horizontalLineToRelative(-9f)
                curveToRelative(-0.12f, 0f, -0.24f, 0f, -0.35f, 0.02f)
                lineTo(9.12f, 7f)
                horizontalLineToRelative(6.38f)
                close()
            }
        }.build()
        return _WindowHeaderHorizontalOff20!!
    }

@Suppress("ObjectPropertyName")
private var _WindowHeaderHorizontalOff20: ImageVector? = null
