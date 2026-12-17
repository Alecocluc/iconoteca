package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.StarHalf20: ImageVector
    get() {
        if (_StarHalf20 != null) {
            return _StarHalf20!!
        }
        _StarHalf20 = ImageVector.Builder(
            name = "StarHalf20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.1f, 2.9f)
                arcToRelative(0.99f, 0.99f, 0f, false, true, 0.9f, -0.56f)
                curveToRelative(0.36f, 0f, 0.71f, 0.19f, 0.9f, 0.56f)
                lineToRelative(1.93f, 3.91f)
                lineToRelative(4.31f, 0.63f)
                arcToRelative(1f, 1f, 0f, false, true, 0.56f, 1.7f)
                lineToRelative(-3.12f, 3.05f)
                lineToRelative(0.73f, 4.3f)
                arcToRelative(1f, 1f, 0f, false, true, -1.45f, 1.05f)
                lineTo(10f, 15.51f)
                lineToRelative(-3.86f, 2.03f)
                arcToRelative(1f, 1f, 0f, false, true, -1.45f, -1.05f)
                lineToRelative(0.74f, -4.3f)
                lineTo(2.3f, 9.14f)
                arcToRelative(1f, 1f, 0f, false, true, 0.56f, -1.7f)
                lineToRelative(4.31f, -0.63f)
                lineTo(9.1f, 2.9f)
                close()
                moveTo(10f, 14.5f)
                arcToRelative(1f, 1f, 0f, false, true, 0.47f, 0.12f)
                lineToRelative(3.86f, 2.03f)
                lineToRelative(-0.74f, -4.3f)
                arcToRelative(1f, 1f, 0f, false, true, 0.29f, -0.89f)
                lineTo(17f, 8.43f)
                lineToRelative(-4.32f, -0.63f)
                arcToRelative(1f, 1f, 0f, false, true, -0.75f, -0.55f)
                lineTo(10f, 3.35f)
                verticalLineTo(14.5f)
                close()
            }
        }.build()
        return _StarHalf20!!
    }

@Suppress("ObjectPropertyName")
private var _StarHalf20: ImageVector? = null
