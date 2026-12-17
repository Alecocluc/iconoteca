package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.HandPoint28: ImageVector
    get() {
        if (_HandPoint28 != null) {
            return _HandPoint28!!
        }
        _HandPoint28 = ImageVector.Builder(
            name = "HandPoint28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13f, 3.5f)
                curveToRelative(-0.83f, 0f, -1.5f, 0.67f, -1.5f, 1.5f)
                verticalLineToRelative(9.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.06f, 0.68f)
                lineToRelative(-2.2f, -1f)
                arcToRelative(3.99f, 3.99f, 0f, false, false, -4.57f, 0.92f)
                curveTo(10.85f, 18f, 13.05f, 21f, 13.97f, 23.5f)
                curveToRelative(0.26f, 0.69f, 0.88f, 1.07f, 1.48f, 0.99f)
                lineToRelative(5.5f, -0.79f)
                curveToRelative(0.5f, -0.07f, 0.9f, -0.44f, 1.03f, -0.93f)
                lineToRelative(1.39f, -5.48f)
                arcToRelative(4.25f, 4.25f, 0f, false, false, -3.64f, -5.26f)
                lineToRelative(-4.57f, -0.53f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.66f, -0.75f)
                verticalLineTo(5f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                close()
                moveTo(10f, 5f)
                arcToRelative(3f, 3f, 0f, true, true, 6f, 0f)
                verticalLineToRelative(5.08f)
                lineToRelative(3.9f, 0.46f)
                arcToRelative(5.75f, 5.75f, 0f, false, true, 4.92f, 7.12f)
                lineToRelative(-1.39f, 5.48f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, -2.27f, 2.05f)
                lineToRelative(-5.5f, 0.78f)
                arcToRelative(2.9f, 2.9f, 0f, false, true, -3.1f, -1.95f)
                curveToRelative(-0.74f, -2.02f, -2.6f, -4.82f, -9.81f, -7.94f)
                curveToRelative(-0.72f, -0.31f, -1f, -1.23f, -0.5f, -1.88f)
                arcToRelative(5.49f, 5.49f, 0f, false, true, 6.61f, -1.63f)
                lineToRelative(1.14f, 0.52f)
                verticalLineTo(5f)
                close()
            }
        }.build()
        return _HandPoint28!!
    }

@Suppress("ObjectPropertyName")
private var _HandPoint28: ImageVector? = null
