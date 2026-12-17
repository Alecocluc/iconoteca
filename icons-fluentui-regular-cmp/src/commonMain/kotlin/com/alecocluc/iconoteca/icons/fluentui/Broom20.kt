package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Broom20: ImageVector
    get() {
        if (_Broom20 != null) {
            return _Broom20!!
        }
        _Broom20 = ImageVector.Builder(
            name = "Broom20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.91f, 2.18f)
                curveToRelative(0.2f, 0.2f, 0.2f, 0.51f, 0f, 0.7f)
                lineToRelative(-5.32f, 5.33f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -0.34f, 6f)
                lineToRelative(-0.66f, 0.66f)
                lineToRelative(-2.09f, 3.48f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.78f, 0.1f)
                lineToRelative(-7.07f, -7.08f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.1f, -0.78f)
                lineTo(5.22f, 8.5f)
                lineToRelative(0.66f, -0.66f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 5.99f, -0.34f)
                lineToRelative(5.32f, -5.32f)
                curveToRelative(0.2f, -0.2f, 0.51f, -0.2f, 0.71f, 0f)
                close()
                moveTo(6.24f, 8.9f)
                lineToRelative(4.95f, 4.95f)
                lineToRelative(0.36f, -0.35f)
                arcTo(3.5f, 3.5f, 0f, true, false, 6.6f, 8.55f)
                lineToRelative(-0.36f, 0.35f)
                close()
                moveToRelative(-0.78f, 0.63f)
                lineTo(2.8f, 11.12f)
                lineToRelative(6.16f, 6.17f)
                lineToRelative(1.6f, -2.66f)
                lineToRelative(-5.11f, -5.1f)
                close()
            }
        }.build()
        return _Broom20!!
    }

@Suppress("ObjectPropertyName")
private var _Broom20: ImageVector? = null
