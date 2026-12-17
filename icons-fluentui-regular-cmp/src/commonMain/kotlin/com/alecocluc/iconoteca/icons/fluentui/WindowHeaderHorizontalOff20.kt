package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.WindowHeaderHorizontalOff20: ImageVector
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
                moveToRelative(12.3f, 13.7f)
                curveToRelative(-0.2f, 0.1f, -0.42f, 0.15f, -0.65f, 0.15f)
                horizontalLineToRelative(-9f)
                arcTo(1.5f, 1.5f, 0f, false, true, 4f, 14.5f)
                verticalLineTo(7f)
                horizontalLineToRelative(2.3f)
                lineToRelative(8.85f, 8.85f)
                close()
                moveTo(16f, 7f)
                verticalLineToRelative(6.88f)
                lineToRelative(0.98f, 0.97f)
                lineToRelative(0.02f, -0.35f)
                verticalLineToRelative(-9f)
                arcTo(2.5f, 2.5f, 0f, false, false, 14.5f, 3f)
                horizontalLineToRelative(-9f)
                curveToRelative(-0.12f, 0f, -0.24f, 0f, -0.35f, 0.02f)
                lineTo(9.12f, 7f)
                horizontalLineTo(16f)
                close()
            }
        }.build()
        return _WindowHeaderHorizontalOff20!!
    }

@Suppress("ObjectPropertyName")
private var _WindowHeaderHorizontalOff20: ImageVector? = null
