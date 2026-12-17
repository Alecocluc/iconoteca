package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Question32: ImageVector
    get() {
        if (_Question32 != null) {
            return _Question32!!
        }
        _Question32 = ImageVector.Builder(
            name = "Question32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.5f, 10.8f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 9f, 0.2f)
                curveToRelative(0f, 1.28f, -0.3f, 2.02f, -0.68f, 2.56f)
                arcToRelative(7.7f, 7.7f, 0f, false, true, -1.47f, 1.46f)
                lineToRelative(-0.28f, 0.25f)
                arcToRelative(9.03f, 9.03f, 0f, false, false, -2.27f, 2.62f)
                arcToRelative(9.96f, 9.96f, 0f, false, false, -1.05f, 4.86f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 2.5f, 0f)
                curveToRelative(0f, -1.78f, 0.33f, -2.9f, 0.75f, -3.67f)
                arcToRelative(6.6f, 6.6f, 0f, false, true, 1.94f, -2.12f)
                curveToRelative(0.62f, -0.52f, 1.37f, -1.14f, 1.94f, -1.97f)
                arcTo(6.71f, 6.71f, 0f, false, false, 23f, 11f)
                arcToRelative(7f, 7f, 0f, false, false, -14f, -0.3f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 2.5f, 0.1f)
                close()
                moveTo(16f, 29f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 0f, -3f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, 3f)
                close()
            }
        }.build()
        return _Question32!!
    }

@Suppress("ObjectPropertyName")
private var _Question32: ImageVector? = null
