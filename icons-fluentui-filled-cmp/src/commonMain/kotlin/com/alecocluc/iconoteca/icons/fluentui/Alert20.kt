package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Alert20: ImageVector
    get() {
        if (_Alert20 != null) {
            return _Alert20!!
        }
        _Alert20 = ImageVector.Builder(
            name = "Alert20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.45f, 16f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -4.9f, 0f)
                horizontalLineToRelative(4.9f)
                close()
                moveTo(10f, 2f)
                arcToRelative(5.92f, 5.92f, 0f, false, true, 5.98f, 5.36f)
                lineToRelative(0.02f, 0.22f)
                verticalLineTo(11.4f)
                lineToRelative(0.95f, 2.6f)
                lineToRelative(0.03f, 0.08f)
                lineToRelative(0.01f, 0.09f)
                verticalLineToRelative(0.08f)
                curveToRelative(0f, 0.32f, -0.19f, 0.6f, -0.51f, 0.71f)
                lineToRelative(-0.12f, 0.03f)
                lineToRelative(-0.11f, 0.01f)
                horizontalLineTo(3.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.74f, -0.76f)
                verticalLineToRelative(-0.12f)
                lineToRelative(0.04f, -0.12f)
                lineTo(4f, 11.4f)
                verticalLineTo(7.57f)
                arcTo(5.9f, 5.9f, 0f, false, true, 10f, 2f)
                close()
            }
        }.build()
        return _Alert20!!
    }

@Suppress("ObjectPropertyName")
private var _Alert20: ImageVector? = null
