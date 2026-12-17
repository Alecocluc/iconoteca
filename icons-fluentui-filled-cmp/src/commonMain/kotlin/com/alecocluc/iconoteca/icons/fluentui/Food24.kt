package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Food24: ImageVector
    get() {
        if (_Food24 != null) {
            return _Food24!!
        }
        _Food24 = ImageVector.Builder(
            name = "Food24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.74f, 2.82f)
                arcToRelative(0.88f, 0.88f, 0f, false, true, 1.76f, 0.06f)
                verticalLineToRelative(4.5f)
                arcToRelative(0.62f, 0.62f, 0f, true, false, 1.25f, 0f)
                verticalLineTo(2.74f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                verticalLineToRelative(4.62f)
                arcToRelative(0.62f, 0.62f, 0f, true, false, 1.25f, 0f)
                verticalLineTo(2.88f)
                arcToRelative(0.88f, 0.88f, 0f, false, true, 1.76f, -0.06f)
                curveToRelative(0.04f, 0.6f, 0.24f, 3.55f, 0.24f, 5.18f)
                arcToRelative(4f, 4f, 0f, false, true, -1.7f, 3.27f)
                curveToRelative(-0.2f, 0.15f, -0.26f, 0.31f, -0.25f, 0.4f)
                curveToRelative(0.12f, 1.87f, 0.45f, 7.01f, 0.45f, 7.83f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -5f, 0f)
                curveToRelative(0f, -0.82f, 0.33f, -5.96f, 0.45f, -7.84f)
                curveToRelative(0.01f, -0.08f, -0.04f, -0.24f, -0.26f, -0.4f)
                arcTo(4f, 4f, 0f, false, true, 3.5f, 8f)
                curveToRelative(0f, -1.63f, 0.2f, -4.57f, 0.24f, -5.18f)
                close()
                moveTo(13f, 7.75f)
                arcTo(5.75f, 5.75f, 0f, false, true, 18.75f, 2f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(8.5f)
                curveToRelative(0f, 0.32f, 0.1f, 1.9f, 0.22f, 3.64f)
                lineToRelative(0.01f, 0.08f)
                curveToRelative(0.13f, 1.91f, 0.27f, 3.99f, 0.27f, 4.53f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -5f, 0f)
                curveToRelative(0f, -0.52f, 0.13f, -2.61f, 0.25f, -4.54f)
                lineToRelative(0.17f, -2.6f)
                lineToRelative(0.03f, -0.36f)
                horizontalLineToRelative(-0.7f)
                curveToRelative(-0.97f, 0f, -1.75f, -0.78f, -1.75f, -1.75f)
                verticalLineToRelative(-2.5f)
                close()
            }
        }.build()
        return _Food24!!
    }

@Suppress("ObjectPropertyName")
private var _Food24: ImageVector? = null
