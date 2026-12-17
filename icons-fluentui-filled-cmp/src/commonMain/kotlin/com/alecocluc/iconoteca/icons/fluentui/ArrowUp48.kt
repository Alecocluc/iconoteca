package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowUp48: ImageVector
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
                moveTo(24f, 44.25f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.5f, -1.5f)
                verticalLineTo(10.91f)
                lineToRelative(-12.18f, 12.4f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, -2.14f, -2.11f)
                lineToRelative(14.75f, -15f)
                arcToRelative(0.61f, 0.61f, 0f, false, true, 0.02f, -0.02f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 2.14f, 0.04f)
                lineTo(39.82f, 21.2f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, -2.14f, 2.1f)
                lineTo(25.5f, 10.91f)
                verticalLineToRelative(31.84f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                close()
            }
        }.build()
        return _ArrowUp48!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowUp48: ImageVector? = null
