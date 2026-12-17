package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.StarHalf28: ImageVector
    get() {
        if (_StarHalf28 != null) {
            return _StarHalf28!!
        }
        _StarHalf28 = ImageVector.Builder(
            name = "StarHalf28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.7f, 3.9f)
                curveToRelative(0.27f, -0.53f, 0.78f, -0.8f, 1.3f, -0.8f)
                reflectiveCurveToRelative(1.04f, 0.27f, 1.3f, 0.8f)
                lineTo(18f, 9.37f)
                lineToRelative(6.01f, 0.87f)
                arcToRelative(1.45f, 1.45f, 0f, false, true, 0.8f, 2.48f)
                lineToRelative(-4.35f, 4.24f)
                lineToRelative(1.03f, 6f)
                arcToRelative(1.45f, 1.45f, 0f, false, true, -2.1f, 1.52f)
                lineTo(14f, 21.64f)
                lineToRelative(-5.38f, 2.83f)
                arcToRelative(1.45f, 1.45f, 0f, false, true, -2.1f, -1.52f)
                lineToRelative(1.02f, -6f)
                lineToRelative(-4.35f, -4.24f)
                curveToRelative(-0.86f, -0.84f, -0.39f, -2.3f, 0.8f, -2.48f)
                lineToRelative(6.02f, -0.87f)
                lineToRelative(2.7f, -5.45f)
                close()
                moveTo(14f, 20.15f)
                curveToRelative(0.23f, 0f, 0.47f, 0.05f, 0.68f, 0.16f)
                lineToRelative(5.31f, 2.8f)
                lineToRelative(-1.01f, -5.92f)
                curveToRelative(-0.08f, -0.47f, 0.07f, -0.95f, 0.41f, -1.28f)
                lineToRelative(4.3f, -4.2f)
                lineToRelative(-5.94f, -0.86f)
                arcToRelative(1.45f, 1.45f, 0f, false, true, -1.1f, -0.8f)
                lineTo(14f, 4.67f)
                verticalLineToRelative(15.48f)
                close()
            }
        }.build()
        return _StarHalf28!!
    }

@Suppress("ObjectPropertyName")
private var _StarHalf28: ImageVector? = null
