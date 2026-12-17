package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Question16: ImageVector
    get() {
        if (_Question16 != null) {
            return _Question16!!
        }
        _Question16 = ImageVector.Builder(
            name = "Question16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 2f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, 3f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 3f, 0f)
                curveToRelative(0f, 0.65f, -0.12f, 1.02f, -0.25f, 1.25f)
                curveToRelative(-0.14f, 0.24f, -0.33f, 0.4f, -0.6f, 0.64f)
                lineToRelative(-0.06f, 0.05f)
                curveToRelative(-0.26f, 0.21f, -0.6f, 0.5f, -0.88f, 0.93f)
                curveToRelative(-0.3f, 0.49f, -0.46f, 1.08f, -0.46f, 1.88f)
                verticalLineToRelative(0.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineToRelative(-0.5f)
                curveToRelative(0f, -0.58f, 0.12f, -0.89f, 0.24f, -1.08f)
                curveToRelative(0.13f, -0.22f, 0.31f, -0.37f, 0.62f, -0.63f)
                curveToRelative(0.28f, -0.23f, 0.66f, -0.55f, 0.94f, -1.05f)
                curveToRelative(0.29f, -0.5f, 0.45f, -1.14f, 0.45f, -1.99f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, -3f)
                close()
                moveToRelative(0f, 12.25f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 2f)
                close()
            }
        }.build()
        return _Question16!!
    }

@Suppress("ObjectPropertyName")
private var _Question16: ImageVector? = null
