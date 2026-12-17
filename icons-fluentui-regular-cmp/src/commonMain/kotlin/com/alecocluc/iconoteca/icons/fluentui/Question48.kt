package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Question48: ImageVector
    get() {
        if (_Question48 != null) {
            return _Question48!!
        }
        _Question48 = ImageVector.Builder(
            name = "Question48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(24f, 5.5f)
                arcToRelative(10f, 10f, 0f, false, false, -10f, 10f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 2.5f, 0f)
                arcToRelative(7.5f, 7.5f, 0f, false, true, 15f, 0f)
                curveToRelative(0f, 1.88f, -0.47f, 2.94f, -1.1f, 3.74f)
                curveToRelative(-0.51f, 0.66f, -1.1f, 1.14f, -1.85f, 1.74f)
                lineToRelative(-0.99f, 0.82f)
                curveToRelative(-1.17f, 1f, -2.4f, 2.27f, -3.33f, 4.29f)
                curveToRelative(-0.92f, 2f, -1.48f, 4.66f, -1.48f, 8.41f)
                verticalLineToRelative(0.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 2.5f, 0f)
                verticalLineToRelative(-0.25f)
                curveToRelative(0f, -3.5f, 0.53f, -5.78f, 1.25f, -7.37f)
                arcToRelative(9.56f, 9.56f, 0f, false, true, 2.69f, -3.43f)
                lineToRelative(0.75f, -0.62f)
                curveToRelative(0.82f, -0.66f, 1.73f, -1.4f, 2.43f, -2.3f)
                curveToRelative(1f, -1.28f, 1.63f, -2.9f, 1.63f, -5.28f)
                arcToRelative(10f, 10f, 0f, false, false, -10f, -10f)
                close()
                moveTo(24f, 42f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 0f, -3f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, 3f)
                close()
            }
        }.build()
        return _Question48!!
    }

@Suppress("ObjectPropertyName")
private var _Question48: ImageVector? = null
