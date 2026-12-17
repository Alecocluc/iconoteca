package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Video16: ImageVector
    get() {
        if (_Video16 != null) {
            return _Video16!!
        }
        _Video16 = ImageVector.Builder(
            name = "Video16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(1f, 5.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 3.5f, 3f)
                horizontalLineToRelative(4f)
                arcTo(2.5f, 2.5f, 0f, false, true, 10f, 5.5f)
                verticalLineToRelative(5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 7.5f, 13f)
                horizontalLineToRelative(-4f)
                arcTo(2.5f, 2.5f, 0f, false, true, 1f, 10.5f)
                verticalLineToRelative(-5f)
                close()
                moveToRelative(12.04f, 6.28f)
                lineTo(10.9f, 10.3f)
                lineToRelative(0.02f, -0.28f)
                verticalLineTo(5.98f)
                curveToRelative(0f, -0.1f, 0f, -0.19f, -0.02f, -0.28f)
                lineToRelative(2.14f, -1.48f)
                curveToRelative(0.82f, -0.57f, 1.96f, 0.02f, 1.96f, 1.03f)
                verticalLineToRelative(5.5f)
                curveToRelative(0f, 1f, -1.14f, 1.6f, -1.96f, 1.03f)
                close()
            }
        }.build()
        return _Video16!!
    }

@Suppress("ObjectPropertyName")
private var _Video16: ImageVector? = null
