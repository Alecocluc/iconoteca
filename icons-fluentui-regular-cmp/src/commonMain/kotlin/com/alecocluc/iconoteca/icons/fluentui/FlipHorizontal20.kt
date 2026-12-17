package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.FlipHorizontal20: ImageVector
    get() {
        if (_FlipHorizontal20 != null) {
            return _FlipHorizontal20!!
        }
        _FlipHorizontal20 = ImageVector.Builder(
            name = "FlipHorizontal20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.92f, 15.77f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.42f, 0.23f)
                horizontalLineToRelative(-6f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineToRelative(-13f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.95f, -0.2f)
                lineToRelative(6f, 13f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.03f, 0.47f)
                close()
                moveTo(12f, 4.77f)
                verticalLineTo(15f)
                horizontalLineToRelative(4.72f)
                lineTo(12f, 4.78f)
                close()
                moveTo(2.5f, 16f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.45f, -0.71f)
                lineToRelative(6f, -13f)
                arcTo(0.5f, 0.5f, 0f, false, true, 9f, 2.5f)
                verticalLineToRelative(13f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                horizontalLineToRelative(-6f)
                close()
            }
        }.build()
        return _FlipHorizontal20!!
    }

@Suppress("ObjectPropertyName")
private var _FlipHorizontal20: ImageVector? = null
