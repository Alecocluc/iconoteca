package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Important28: ImageVector
    get() {
        if (_Important28 != null) {
            return _Important28!!
        }
        _Important28 = ImageVector.Builder(
            name = "Important28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14f, 20f)
                arcToRelative(3f, 3f, 0f, true, true, 0f, 6f)
                arcToRelative(3f, 3f, 0f, false, true, 0f, -6f)
                close()
                moveToRelative(0f, 1.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 0f, 3f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, -3f)
                close()
                moveTo(14f, 2f)
                arcToRelative(5f, 5f, 0f, false, true, 5f, 5f)
                curveToRelative(0f, 0.54f, -0.13f, 1.26f, -0.3f, 2.02f)
                curveToRelative(-0.18f, 0.78f, -0.43f, 1.66f, -0.7f, 2.55f)
                curveToRelative(-0.55f, 1.78f, -1.2f, 3.62f, -1.61f, 4.77f)
                arcTo(2.53f, 2.53f, 0f, false, true, 14f, 18f)
                arcToRelative(2.53f, 2.53f, 0f, false, true, -2.39f, -1.66f)
                curveToRelative(-0.41f, -1.15f, -1.06f, -2.99f, -1.6f, -4.77f)
                curveToRelative(-0.28f, -0.89f, -0.53f, -1.77f, -0.7f, -2.55f)
                arcTo(9.74f, 9.74f, 0f, false, true, 9f, 7f)
                arcToRelative(5f, 5f, 0f, false, true, 5f, -5f)
                close()
                moveToRelative(0f, 1.5f)
                arcTo(3.5f, 3.5f, 0f, false, false, 10.5f, 7f)
                curveToRelative(0f, 0.36f, 0.1f, 0.93f, 0.26f, 1.68f)
                curveToRelative(0.18f, 0.73f, 0.41f, 1.58f, 0.68f, 2.45f)
                arcToRelative(101.9f, 101.9f, 0f, false, false, 1.58f, 4.7f)
                curveToRelative(0.15f, 0.4f, 0.54f, 0.67f, 0.98f, 0.67f)
                curveToRelative(0.44f, 0f, 0.83f, -0.27f, 0.98f, -0.67f)
                arcToRelative(101.9f, 101.9f, 0f, false, false, 1.58f, -4.7f)
                curveToRelative(0.27f, -0.87f, 0.5f, -1.72f, 0.68f, -2.45f)
                curveToRelative(0.17f, -0.75f, 0.26f, -1.32f, 0.26f, -1.68f)
                arcTo(3.5f, 3.5f, 0f, false, false, 14f, 3.5f)
                close()
            }
        }.build()
        return _Important28!!
    }

@Suppress("ObjectPropertyName")
private var _Important28: ImageVector? = null
