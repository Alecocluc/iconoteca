package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.HandPoint24: ImageVector
    get() {
        if (_HandPoint24 != null) {
            return _HandPoint24!!
        }
        _HandPoint24 = ImageVector.Builder(
            name = "HandPoint24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.5f, 3.5f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineTo(12f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.02f, 0.7f)
                lineToRelative(-2.51f, -0.96f)
                arcToRelative(2.84f, 2.84f, 0f, false, false, -3.26f, 0.9f)
                curveToRelative(5.5f, 2.45f, 7.56f, 4.8f, 8.48f, 6.82f)
                curveToRelative(0.33f, 0.73f, 0.98f, 1.12f, 1.58f, 1.02f)
                lineToRelative(3.45f, -0.53f)
                curveToRelative(0.5f, -0.07f, 0.9f, -0.44f, 1.03f, -0.93f)
                lineToRelative(1.15f, -4.63f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, -2.65f, -4f)
                lineToRelative(-3.62f, -0.57f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.63f, -0.74f)
                verticalLineTo(4.5f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                close()
                moveTo(9f, 4.5f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, 5f, 0f)
                verticalLineToRelative(3.94f)
                lineToRelative(2.98f, 0.47f)
                arcToRelative(4.75f, 4.75f, 0f, false, true, 3.87f, 5.84f)
                lineToRelative(-1.15f, 4.63f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, -2.25f, 2.05f)
                lineToRelative(-3.45f, 0.54f)
                curveToRelative(-1.45f, 0.22f, -2.65f, -0.73f, -3.18f, -1.89f)
                curveToRelative(-0.73f, -1.61f, -2.52f, -3.83f, -8.19f, -6.28f)
                curveToRelative(-0.54f, -0.24f, -0.8f, -0.91f, -0.5f, -1.47f)
                arcToRelative(4.34f, 4.34f, 0f, false, true, 5.38f, -2f)
                lineToRelative(1.49f, 0.58f)
                verticalLineTo(4.5f)
                close()
            }
        }.build()
        return _HandPoint24!!
    }

@Suppress("ObjectPropertyName")
private var _HandPoint24: ImageVector? = null
