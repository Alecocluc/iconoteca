package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.BoxArrowUp20: ImageVector
    get() {
        if (_BoxArrowUp20 != null) {
            return _BoxArrowUp20!!
        }
        _BoxArrowUp20 = ImageVector.Builder(
            name = "BoxArrowUp20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.42f, 5f)
                lineTo(14.38f, 6.2f)
                lineToRelative(-7.5f, -3f)
                lineToRelative(1.82f, -0.73f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, 2.6f, 0f)
                lineToRelative(5.76f, 2.3f)
                curveToRelative(0.13f, 0.06f, 0.25f, 0.13f, 0.36f, 0.21f)
                close()
                moveTo(10f, 7.95f)
                lineToRelative(3.03f, -1.21f)
                lineToRelative(-7.5f, -3f)
                lineToRelative(-2.59f, 1.03f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -0.36f, 0.21f)
                lineTo(10f, 7.96f)
                close()
                moveTo(2f, 6.18f)
                curveToRelative(0f, -0.11f, 0.01f, -0.22f, 0.04f, -0.33f)
                lineTo(9.5f, 8.84f)
                verticalLineToRelative(3.36f)
                arcToRelative(5.48f, 5.48f, 0f, false, false, 0f, 4.6f)
                verticalLineToRelative(0.93f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -0.8f, -0.21f)
                lineToRelative(-5.76f, -2.3f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -0.94f, -1.4f)
                verticalLineTo(6.18f)
                close()
                moveToRelative(16f, 0f)
                verticalLineToRelative(4.08f)
                arcToRelative(5.48f, 5.48f, 0f, false, false, -7.5f, 0.46f)
                verticalLineTo(8.84f)
                lineToRelative(7.46f, -2.99f)
                curveToRelative(0.03f, 0.1f, 0.04f, 0.22f, 0.04f, 0.33f)
                close()
                moveTo(14.5f, 19f)
                arcToRelative(4.5f, 4.5f, 0f, true, false, 0f, -9f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 0f, 9f)
                close()
                moveToRelative(0.35f, -6.86f)
                lineToRelative(2f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.7f, 0.71f)
                lineTo(15f, 13.71f)
                verticalLineToRelative(2.79f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineToRelative(-2.8f)
                lineToRelative(-1.15f, 1.15f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.7f, -0.7f)
                lineToRelative(2f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.35f, -0.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.35f, 0.14f)
                close()
            }
        }.build()
        return _BoxArrowUp20!!
    }

@Suppress("ObjectPropertyName")
private var _BoxArrowUp20: ImageVector? = null
