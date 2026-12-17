package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Sport16: ImageVector
    get() {
        if (_Sport16 != null) {
            return _Sport16!!
        }
        _Sport16 = ImageVector.Builder(
            name = "Sport16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.53f, 4.28f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, -0.8f, -1.3f)
                lineToRelative(-1.75f, 1.74f)
                arcToRelative(2f, 2f, 0f, false, false, 2.55f, -0.44f)
                close()
                moveToRelative(-3.25f, -0.26f)
                lineToRelative(1.74f, -1.75f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, -1.3f, -0.8f)
                arcToRelative(2f, 2f, 0f, false, false, -0.44f, 2.55f)
                close()
                moveTo(10f, 3f)
                curveToRelative(0f, 0.65f, 0.2f, 1.25f, 0.55f, 1.74f)
                lineToRelative(-0.8f, 0.8f)
                lineToRelative(-3.49f, -3.49f)
                arcToRelative(5.48f, 5.48f, 0f, false, true, 4.4f, -0.93f)
                arcTo(2.99f, 2.99f, 0f, false, false, 10f, 3f)
                close()
                moveToRelative(0.46f, 3.25f)
                lineToRelative(0.8f, -0.8f)
                arcToRelative(2.99f, 2.99f, 0f, false, false, 3.62f, -0.11f)
                arcToRelative(5.53f, 5.53f, 0f, false, true, -0.94f, 4.4f)
                lineToRelative(-3.48f, -3.49f)
                close()
                moveToRelative(2.82f, 4.24f)
                lineTo(9.75f, 6.96f)
                lineToRelative(-0.6f, 0.6f)
                arcToRelative(7.47f, 7.47f, 0f, false, true, 1.82f, 4.24f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, 2.31f, -1.3f)
                close()
                moveTo(4.2f, 5.03f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 1.3f, -2.31f)
                lineToRelative(3.54f, 3.53f)
                lineToRelative(-0.6f, 0.6f)
                arcTo(7.47f, 7.47f, 0f, false, false, 4.2f, 5.03f)
                close()
                moveTo(2.5f, 6f)
                curveTo(1.67f, 6f, 1f, 6.67f, 1f, 7.5f)
                verticalLineToRelative(1f)
                arcTo(6.5f, 6.5f, 0f, false, false, 7.5f, 15f)
                horizontalLineToRelative(1f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineToRelative(-1f)
                arcTo(6.5f, 6.5f, 0f, false, false, 3.5f, 6f)
                horizontalLineToRelative(-1f)
                close()
                moveToRelative(1.9f, 3.4f)
                curveToRelative(0.2f, -0.2f, 0.5f, -0.2f, 0.7f, 0f)
                lineToRelative(1.5f, 1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.7f)
                lineToRelative(-1.5f, -1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.7f)
                close()
            }
        }.build()
        return _Sport16!!
    }

@Suppress("ObjectPropertyName")
private var _Sport16: ImageVector? = null
