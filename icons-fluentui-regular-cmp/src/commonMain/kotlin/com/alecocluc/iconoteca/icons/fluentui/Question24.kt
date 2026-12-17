package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Question24: ImageVector
    get() {
        if (_Question24 != null) {
            return _Question24!!
        }
        _Question24 = ImageVector.Builder(
            name = "Question24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 4f)
                arcToRelative(5f, 5f, 0f, false, false, -5f, 5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, 7f, 0f)
                curveToRelative(0f, 0.85f, -0.22f, 1.42f, -0.53f, 1.86f)
                arcToRelative(5.82f, 5.82f, 0f, false, true, -1.44f, 1.34f)
                curveToRelative(-1f, 0.77f, -2.28f, 1.73f, -2.28f, 3.8f)
                verticalLineToRelative(0.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineTo(16f)
                curveToRelative(0f, -1.32f, 0.71f, -1.86f, 1.79f, -2.68f)
                lineToRelative(0.04f, -0.04f)
                curveToRelative(0.53f, -0.4f, 1.15f, -0.88f, 1.62f, -1.56f)
                arcTo(5f, 5f, 0f, false, false, 12f, 4f)
                close()
                moveToRelative(0f, 17f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 2f)
                close()
            }
        }.build()
        return _Question24!!
    }

@Suppress("ObjectPropertyName")
private var _Question24: ImageVector? = null
