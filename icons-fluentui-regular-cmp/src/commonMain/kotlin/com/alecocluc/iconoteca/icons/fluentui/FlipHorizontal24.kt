package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.FlipHorizontal24: ImageVector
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
                moveTo(21.88f, 19.66f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.63f, 0.34f)
                horizontalLineToRelative(-7.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                verticalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.43f, -0.31f)
                lineToRelative(7.5f, 16.5f)
                curveToRelative(0.1f, 0.23f, 0.09f, 0.5f, -0.05f, 0.72f)
                close()
                moveTo(14.5f, 6.2f)
                verticalLineTo(18.5f)
                horizontalLineToRelative(5.59f)
                lineTo(14.5f, 6.21f)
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
