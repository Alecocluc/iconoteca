package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.StarOneQuarter16: ImageVector
    get() {
        if (_StarOneQuarter16 != null) {
            return _StarOneQuarter16!!
        }
        _StarOneQuarter16 = ImageVector.Builder(
            name = "StarOneQuarter16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.8f, 2.1f)
                arcToRelative(0.9f, 0.9f, 0f, false, false, -1.6f, 0f)
                lineTo(5.66f, 5.18f)
                lineToRelative(-3.4f, 0.5f)
                arcToRelative(0.9f, 0.9f, 0f, false, false, -0.5f, 1.53f)
                lineToRelative(2.46f, 2.4f)
                lineTo(3.65f, 13f)
                arcToRelative(0.9f, 0.9f, 0f, false, false, 1.3f, 0.95f)
                lineTo(8f, 12.35f)
                lineToRelative(3.04f, 1.6f)
                arcToRelative(0.9f, 0.9f, 0f, false, false, 1.3f, -0.95f)
                lineToRelative(-0.57f, -3.39f)
                lineToRelative(2.46f, -2.4f)
                arcToRelative(0.9f, 0.9f, 0f, false, false, -0.5f, -1.53f)
                lineToRelative(-3.4f, -0.5f)
                lineTo(8.8f, 2.1f)
                close()
                moveTo(6f, 12.27f)
                verticalLineTo(6.14f)
                arcToRelative(0.9f, 0.9f, 0f, false, false, 0.55f, -0.47f)
                lineTo(8f, 2.73f)
                lineToRelative(1.46f, 2.94f)
                arcToRelative(0.9f, 0.9f, 0f, false, false, 0.67f, 0.5f)
                lineToRelative(3.26f, 0.47f)
                lineToRelative(-2.36f, 2.3f)
                arcToRelative(0.9f, 0.9f, 0f, false, false, -0.26f, 0.79f)
                lineToRelative(0.56f, 3.24f)
                lineToRelative(-2.91f, -1.53f)
                arcToRelative(0.9f, 0.9f, 0f, false, false, -0.84f, 0f)
                lineTo(6f, 12.27f)
                close()
            }
        }.build()
        return _StarOneQuarter16!!
    }

@Suppress("ObjectPropertyName")
private var _StarOneQuarter16: ImageVector? = null
