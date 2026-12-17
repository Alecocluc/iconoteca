package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.FlipHorizontal16: ImageVector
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
                moveTo(14.88f, 12.65f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.63f, 0.35f)
                horizontalLineToRelative(-4.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                verticalLineToRelative(-9.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.43f, -0.32f)
                lineToRelative(4.5f, 9.5f)
                curveToRelative(0.1f, 0.23f, 0.1f, 0.5f, -0.05f, 0.72f)
                close()
                moveTo(10.5f, 6.1f)
                verticalLineToRelative(5.41f)
                horizontalLineToRelative(2.56f)
                lineTo(10.5f, 6.09f)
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
