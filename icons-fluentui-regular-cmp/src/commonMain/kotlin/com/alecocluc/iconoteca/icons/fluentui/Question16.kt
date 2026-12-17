package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Question16: ImageVector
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
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                arcToRelative(2f, 2f, 0f, false, true, 4f, 0f)
                curveToRelative(0f, 0.68f, -0.14f, 1.08f, -0.31f, 1.36f)
                curveToRelative(-0.19f, 0.3f, -0.43f, 0.5f, -0.75f, 0.75f)
                lineToRelative(-0.02f, 0.02f)
                curveToRelative(-0.3f, 0.24f, -0.67f, 0.53f, -0.95f, 0.98f)
                curveToRelative(-0.3f, 0.47f, -0.47f, 1.07f, -0.47f, 1.89f)
                verticalLineToRelative(0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(10f)
                curveToRelative(0f, -0.68f, 0.14f, -1.08f, 0.31f, -1.36f)
                curveToRelative(0.19f, -0.3f, 0.43f, -0.5f, 0.75f, -0.75f)
                lineToRelative(0.02f, -0.02f)
                curveToRelative(0.3f, -0.24f, 0.67f, -0.53f, 0.95f, -0.98f)
                curveToRelative(0.3f, -0.47f, 0.47f, -1.07f, 0.47f, -1.89f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, -3f)
                close()
                moveToRelative(0f, 12f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0f, -1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                close()
            }
        }.build()
        return _Question16!!
    }

@Suppress("ObjectPropertyName")
private var _Question16: ImageVector? = null
