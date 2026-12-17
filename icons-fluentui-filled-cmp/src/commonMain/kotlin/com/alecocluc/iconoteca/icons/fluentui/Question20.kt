package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Question20: ImageVector
    get() {
        if (_Question20 != null) {
            return _Question20!!
        }
        _Question20 = ImageVector.Builder(
            name = "Question20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 3f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                arcTo(2.5f, 2.5f, 0f, false, true, 10f, 4.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 12.5f, 7f)
                curveToRelative(0f, 0.6f, -0.16f, 0.97f, -0.37f, 1.27f)
                arcToRelative(5f, 5f, 0f, false, true, -0.97f, 0.92f)
                curveToRelative(-0.4f, 0.33f, -0.9f, 0.73f, -1.28f, 1.3f)
                curveToRelative(-0.39f, 0.58f, -0.63f, 1.3f, -0.63f, 2.26f)
                verticalLineToRelative(0.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineToRelative(-0.5f)
                curveToRelative(0f, -0.67f, 0.16f, -1.1f, 0.38f, -1.43f)
                curveToRelative(0.23f, -0.35f, 0.55f, -0.62f, 0.97f, -0.96f)
                lineToRelative(0.06f, -0.05f)
                curveToRelative(0.38f, -0.3f, 0.84f, -0.67f, 1.2f, -1.17f)
                curveTo(13.74f, 8.6f, 14f, 7.9f, 14f, 7f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, -4f)
                close()
                moveToRelative(0f, 14f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 2f)
                close()
            }
        }.build()
        return _Question20!!
    }

@Suppress("ObjectPropertyName")
private var _Question20: ImageVector? = null
