package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Question28: ImageVector
    get() {
        if (_Question28 != null) {
            return _Question28!!
        }
        _Question28 = ImageVector.Builder(
            name = "Question28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14f, 4f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, 6f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                curveToRelative(0f, 1.06f, -0.26f, 1.74f, -0.61f, 2.27f)
                curveToRelative(-0.36f, 0.53f, -0.84f, 0.95f, -1.44f, 1.48f)
                lineToRelative(-0.1f, 0.1f)
                arcToRelative(8.85f, 8.85f, 0f, false, false, -1.93f, 2.14f)
                arcToRelative(7.15f, 7.15f, 0f, false, false, -0.92f, 3.76f)
                verticalLineTo(20f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                verticalLineToRelative(-0.25f)
                curveToRelative(0f, -1.28f, 0.28f, -2.12f, 0.64f, -2.74f)
                arcToRelative(6.94f, 6.94f, 0f, false, true, 1.66f, -1.79f)
                curveToRelative(0.57f, -0.5f, 1.24f, -1.07f, 1.75f, -1.84f)
                curveToRelative(0.58f, -0.87f, 0.95f, -1.94f, 0.95f, -3.38f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, -6f)
                close()
                moveToRelative(0f, 21.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, -2.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 0f, 2.5f)
                close()
            }
        }.build()
        return _Question28!!
    }

@Suppress("ObjectPropertyName")
private var _Question28: ImageVector? = null
