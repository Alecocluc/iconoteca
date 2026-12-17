package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowUp48: ImageVector
    get() {
        if (_ArrowUp48 != null) {
            return _ArrowUp48!!
        }
        _ArrowUp48 = ImageVector.Builder(
            name = "ArrowUp48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(24f, 44f)
                curveToRelative(-0.69f, 0f, -1.25f, -0.56f, -1.25f, -1.25f)
                verticalLineTo(10.3f)
                lineToRelative(-12.6f, 12.83f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, -1.8f, -1.76f)
                lineTo(23.1f, 6.4f)
                lineToRelative(0.02f, -0.03f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 1.8f, 0.04f)
                lineToRelative(14.72f, 14.97f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, -1.78f, 1.76f)
                lineTo(25.25f, 10.3f)
                verticalLineToRelative(32.45f)
                curveToRelative(0f, 0.69f, -0.56f, 1.25f, -1.25f, 1.25f)
                close()
            }
        }.build()
        return _ArrowUp48!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowUp48: ImageVector? = null
