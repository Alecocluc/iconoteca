package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.StarHalf16: ImageVector
    get() {
        if (_StarHalf16 != null) {
            return _StarHalf16!!
        }
        _StarHalf16 = ImageVector.Builder(
            name = "StarHalf16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.67f, 5.18f)
                lineTo(7.2f, 2.1f)
                curveToRelative(0.17f, -0.33f, 0.49f, -0.5f, 0.81f, -0.5f)
                curveToRelative(0.32f, 0f, 0.64f, 0.17f, 0.8f, 0.5f)
                lineToRelative(1.53f, 3.08f)
                lineToRelative(3.4f, 0.5f)
                arcToRelative(0.9f, 0.9f, 0f, false, true, 0.5f, 1.53f)
                lineToRelative(-2.46f, 2.4f)
                lineToRelative(0.58f, 3.39f)
                arcToRelative(0.9f, 0.9f, 0f, false, true, -1.3f, 0.95f)
                lineTo(8f, 12.35f)
                lineToRelative(-3.04f, 1.6f)
                arcToRelative(0.9f, 0.9f, 0f, false, true, -1.3f, -0.95f)
                lineToRelative(0.57f, -3.39f)
                lineToRelative(-2.46f, -2.4f)
                arcToRelative(0.9f, 0.9f, 0f, false, true, 0.5f, -1.53f)
                lineToRelative(3.4f, -0.5f)
                close()
                moveTo(8f, 11.34f)
                arcToRelative(0.9f, 0.9f, 0f, false, true, 0.42f, 0.1f)
                lineToRelative(2.9f, 1.53f)
                lineToRelative(-0.55f, -3.24f)
                arcToRelative(0.9f, 0.9f, 0f, false, true, 0.26f, -0.8f)
                lineToRelative(2.36f, -2.3f)
                lineToRelative(-3.26f, -0.46f)
                arcToRelative(0.9f, 0.9f, 0f, false, true, -0.67f, -0.5f)
                lineTo(8f, 2.73f)
                verticalLineToRelative(8.6f)
                close()
            }
        }.build()
        return _StarHalf16!!
    }

@Suppress("ObjectPropertyName")
private var _StarHalf16: ImageVector? = null
