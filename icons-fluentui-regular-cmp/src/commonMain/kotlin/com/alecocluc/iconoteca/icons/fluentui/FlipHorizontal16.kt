package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.FlipHorizontal16: ImageVector
    get() {
        if (_FlipHorizontal16 != null) {
            return _FlipHorizontal16!!
        }
        _FlipHorizontal16 = ImageVector.Builder(
            name = "FlipHorizontal16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.93f, 12.76f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.43f, 0.24f)
                horizontalLineToRelative(-5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineToRelative(-10f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.95f, -0.22f)
                lineToRelative(5f, 10f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.02f, 0.48f)
                close()
                moveTo(10f, 4.62f)
                verticalLineTo(12f)
                horizontalLineToRelative(3.7f)
                lineTo(10f, 4.62f)
                close()
                moveTo(1.5f, 13f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.45f, -0.72f)
                lineToRelative(5f, -10f)
                arcTo(0.5f, 0.5f, 0f, false, true, 7f, 2.5f)
                verticalLineToRelative(10f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                horizontalLineToRelative(-5f)
                close()
            }
        }.build()
        return _FlipHorizontal16!!
    }

@Suppress("ObjectPropertyName")
private var _FlipHorizontal16: ImageVector? = null
