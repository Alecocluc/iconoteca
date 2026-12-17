package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Broom20: ImageVector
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
                lineTo(13.3f, 7.5f)
                arcToRelative(5.6f, 5.6f, 0f, false, false, -0.7f, -0.7f)
                lineToRelative(4.6f, -4.62f)
                curveToRelative(0.2f, -0.2f, 0.51f, -0.2f, 0.71f, 0f)
                close()
                moveToRelative(-5.66f, 5.66f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, -6.36f, 0f)
                lineToRelative(-0.42f, 0.42f)
                lineToRelative(6.36f, 6.36f)
                lineToRelative(0.42f, -0.42f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 0f, -6.36f)
                close()
                moveToRelative(-10.5f, 2.75f)
                lineToRelative(2.9f, -1.74f)
                lineToRelative(6.5f, 6.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.1f, 0.08f)
                lineTo(9.5f, 18.35f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.78f, 0.1f)
                lineToRelative(-7.07f, -7.08f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.1f, -0.78f)
                close()
            }
        }.build()
        return _Broom20!!
    }

@Suppress("ObjectPropertyName")
private var _Broom20: ImageVector? = null
