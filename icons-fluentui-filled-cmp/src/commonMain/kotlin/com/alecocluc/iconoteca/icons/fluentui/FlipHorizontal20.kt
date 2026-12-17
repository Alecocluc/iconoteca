package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.FlipHorizontal20: ImageVector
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
                moveTo(17.88f, 15.66f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.63f, 0.34f)
                horizontalLineToRelative(-5.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                verticalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.44f, -0.3f)
                lineToRelative(5.5f, 12.5f)
                curveToRelative(0.1f, 0.23f, 0.08f, 0.5f, -0.06f, 0.71f)
                close()
                moveTo(12.5f, 6.32f)
                verticalLineToRelative(8.18f)
                horizontalLineToRelative(3.6f)
                lineToRelative(-3.6f, -8.18f)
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
