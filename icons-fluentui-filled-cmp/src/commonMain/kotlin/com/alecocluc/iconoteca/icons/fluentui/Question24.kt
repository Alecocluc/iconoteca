package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Question24: ImageVector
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
                arcToRelative(1f, 1f, 0f, false, false, 2f, 0f)
                arcToRelative(3f, 3f, 0f, true, true, 6f, 0f)
                curveToRelative(0f, 0.82f, -0.2f, 1.3f, -0.44f, 1.63f)
                curveToRelative(-0.26f, 0.36f, -0.62f, 0.64f, -1.13f, 0.98f)
                lineToRelative(-0.11f, 0.08f)
                curveToRelative(-0.45f, 0.3f, -1.02f, 0.7f, -1.47f, 1.25f)
                arcTo(3.89f, 3.89f, 0f, false, false, 11f, 15.5f)
                verticalLineToRelative(0.5f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                verticalLineToRelative(-0.5f)
                curveToRelative(0f, -0.66f, 0.18f, -1.02f, 0.4f, -1.3f)
                curveToRelative(0.26f, -0.31f, 0.6f, -0.55f, 1.11f, -0.9f)
                lineToRelative(0.06f, -0.04f)
                arcToRelative(6.2f, 6.2f, 0f, false, false, 1.62f, -1.47f)
                curveToRelative(0.5f, -0.7f, 0.81f, -1.6f, 0.81f, -2.79f)
                arcToRelative(5f, 5f, 0f, false, false, -5f, -5f)
                close()
                moveToRelative(0f, 17.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, -2.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 0f, 2.5f)
                close()
            }
        }.build()
        return _Question24!!
    }

@Suppress("ObjectPropertyName")
private var _Question24: ImageVector? = null
