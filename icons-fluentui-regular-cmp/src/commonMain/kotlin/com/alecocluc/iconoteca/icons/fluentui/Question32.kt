package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Question32: ImageVector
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
                moveTo(11f, 11f)
                arcToRelative(5f, 5f, 0f, false, true, 10f, 0f)
                curveToRelative(0f, 1.46f, -0.33f, 2.31f, -0.76f, 2.92f)
                curveToRelative(-0.41f, 0.6f, -0.95f, 1.01f, -1.63f, 1.55f)
                lineToRelative(-0.23f, 0.18f)
                arcToRelative(8.56f, 8.56f, 0f, false, false, -2.31f, 2.52f)
                arcTo(9.54f, 9.54f, 0f, false, false, 15f, 23f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                curveToRelative(0f, -1.87f, 0.35f, -3.04f, 0.8f, -3.84f)
                arcToRelative(6.62f, 6.62f, 0f, false, true, 1.82f, -1.94f)
                lineToRelative(0.23f, -0.18f)
                curveToRelative(0.66f, -0.52f, 1.44f, -1.12f, 2.03f, -1.97f)
                arcTo(6.8f, 6.8f, 0f, false, false, 23f, 11f)
                arcToRelative(7f, 7f, 0f, true, false, -14f, 0f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                close()
                moveToRelative(5f, 17.75f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, -2.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 0f, 2.5f)
                close()
            }
        }.build()
        return _Question32!!
    }

@Suppress("ObjectPropertyName")
private var _Question32: ImageVector? = null
