package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.StarOneQuarter28: ImageVector
    get() {
        if (_StarOneQuarter28 != null) {
            return _StarOneQuarter28!!
        }
        _StarOneQuarter28 = ImageVector.Builder(
            name = "StarOneQuarter28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15.3f, 3.9f)
                arcToRelative(1.45f, 1.45f, 0f, false, false, -2.6f, 0f)
                lineToRelative(-2.69f, 5.46f)
                lineToRelative(-6.02f, 0.87f)
                arcToRelative(1.45f, 1.45f, 0f, false, false, -0.8f, 2.48f)
                lineToRelative(4.35f, 4.24f)
                lineToRelative(-1.02f, 6f)
                curveToRelative(-0.11f, 0.63f, 0.19f, 1.18f, 0.66f, 1.47f)
                curveToRelative(0.4f, 0.26f, 0.94f, 0.32f, 1.44f, 0.05f)
                lineTo(14f, 21.64f)
                lineToRelative(5.38f, 2.83f)
                curveToRelative(1.07f, 0.56f, 2.31f, -0.34f, 2.1f, -1.52f)
                lineToRelative(-1.02f, -6f)
                lineToRelative(4.35f, -4.24f)
                curveToRelative(0.86f, -0.84f, 0.39f, -2.3f, -0.8f, -2.48f)
                lineToRelative(-6.02f, -0.87f)
                lineToRelative(-2.69f, -5.45f)
                close()
                moveTo(11f, 21.54f)
                verticalLineTo(10.49f)
                curveToRelative(0.14f, -0.12f, 0.26f, -0.27f, 0.34f, -0.44f)
                lineTo(14f, 4.66f)
                lineToRelative(2.66f, 5.39f)
                curveToRelative(0.21f, 0.43f, 0.62f, 0.72f, 1.1f, 0.8f)
                lineToRelative(5.93f, 0.85f)
                lineToRelative(-4.3f, 4.2f)
                curveToRelative(-0.34f, 0.33f, -0.5f, 0.8f, -0.41f, 1.28f)
                lineToRelative(1.01f, 5.92f)
                lineToRelative(-5.31f, -2.8f)
                arcToRelative(1.45f, 1.45f, 0f, false, false, -1.35f, 0f)
                lineTo(11f, 21.53f)
                close()
            }
        }.build()
        return _StarOneQuarter28!!
    }

@Suppress("ObjectPropertyName")
private var _StarOneQuarter28: ImageVector? = null
