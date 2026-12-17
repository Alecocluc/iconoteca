package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.FlipHorizontal24: ImageVector
    get() {
        if (_FlipHorizontal24 != null) {
            return _FlipHorizontal24!!
        }
        _FlipHorizontal24 = ImageVector.Builder(
            name = "FlipHorizontal24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21.84f, 19.55f)
                arcTo(1f, 1f, 0f, false, true, 21f, 20f)
                horizontalLineToRelative(-7f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineTo(3f)
                arcToRelative(1f, 1f, 0f, false, true, 1.92f, -0.4f)
                lineToRelative(7f, 16f)
                arcToRelative(1f, 1f, 0f, false, true, -0.08f, 0.95f)
                close()
                moveTo(15f, 7.78f)
                verticalLineTo(18f)
                horizontalLineToRelative(4.47f)
                lineTo(15f, 7.78f)
                close()
                moveTo(2.5f, 20f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.45f, -0.71f)
                lineToRelative(8f, -17f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.95f, 0.21f)
                verticalLineToRelative(17f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                horizontalLineToRelative(-8f)
                close()
            }
        }.build()
        return _FlipHorizontal24!!
    }

@Suppress("ObjectPropertyName")
private var _FlipHorizontal24: ImageVector? = null
