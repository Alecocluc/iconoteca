package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.FlashPlay20: ImageVector
    get() {
        if (_FlashPlay20 != null) {
            return _FlashPlay20!!
        }
        _FlashPlay20 = ImageVector.Builder(
            name = "FlashPlay20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.21f, 2f)
                curveToRelative(-0.47f, 0f, -0.89f, 0.31f, -1.02f, 0.77f)
                lineToRelative(-2.25f, 7.87f)
                curveToRelative(-0.2f, 0.68f, 0.32f, 1.36f, 1.02f, 1.36f)
                horizontalLineToRelative(1.27f)
                lineToRelative(-1.17f, 4.68f)
                curveToRelative(-0.26f, 1.05f, 1.04f, 1.78f, 1.8f, 1f)
                lineToRelative(2.21f, -2.27f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 6.22f, -6.35f)
                lineToRelative(0.24f, -0.24f)
                curveToRelative(0.65f, -0.68f, 0.19f, -1.82f, -0.76f, -1.82f)
                horizontalLineToRelative(-2.56f)
                lineToRelative(1.26f, -3.6f)
                curveToRelative(0.23f, -0.69f, -0.28f, -1.4f, -1f, -1.4f)
                horizontalLineTo(7.2f)
                close()
                moveTo(19f, 14.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 9f, 0f)
                close()
                moveToRelative(-2.29f, -0.44f)
                lineToRelative(-2.97f, -1.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.74f, 0.44f)
                verticalLineToRelative(3.3f)
                curveToRelative(0f, 0.38f, 0.41f, 0.62f, 0.74f, 0.44f)
                lineToRelative(2.97f, -1.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.88f)
                close()
            }
        }.build()
        return _FlashPlay20!!
    }

@Suppress("ObjectPropertyName")
private var _FlashPlay20: ImageVector? = null
