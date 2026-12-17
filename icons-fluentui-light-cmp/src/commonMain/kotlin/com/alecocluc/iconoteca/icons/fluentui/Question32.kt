package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Light.Question32: ImageVector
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
                moveTo(10f, 11f)
                arcToRelative(6f, 6f, 0f, false, true, 12f, 0f)
                curveToRelative(0f, 1.68f, -0.38f, 2.7f, -0.92f, 3.43f)
                curveToRelative(-0.5f, 0.7f, -1.16f, 1.17f, -1.9f, 1.7f)
                lineToRelative(-0.22f, 0.17f)
                curveToRelative(-0.82f, 0.6f, -1.7f, 1.28f, -2.37f, 2.4f)
                curveToRelative(-0.67f, 1.11f, -1.09f, 2.61f, -1.09f, 4.8f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                curveToRelative(0f, -2.06f, 0.4f, -3.37f, 0.94f, -4.3f)
                arcToRelative(7.09f, 7.09f, 0f, false, true, 2.34f, -2.26f)
                arcToRelative(8.84f, 8.84f, 0f, false, false, 2.1f, -1.92f)
                arcTo(6.53f, 6.53f, 0f, false, false, 23f, 11f)
                arcToRelative(7f, 7f, 0f, true, false, -14f, 0f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                close()
                moveToRelative(6f, 18f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 2f)
                close()
            }
        }.build()
        return _Question32!!
    }

@Suppress("ObjectPropertyName")
private var _Question32: ImageVector? = null
