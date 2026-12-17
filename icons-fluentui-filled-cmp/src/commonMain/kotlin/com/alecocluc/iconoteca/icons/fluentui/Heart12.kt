package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Heart12: ImageVector
    get() {
        if (_Heart12 != null) {
            return _Heart12!!
        }
        _Heart12 = ImageVector.Builder(
            name = "Heart12",
            defaultWidth = 12.dp,
            defaultHeight = 12.dp,
            viewportWidth = 12f,
            viewportHeight = 12f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.66f, 2.74f)
                arcToRelative(2.4f, 2.4f, 0f, false, false, -3.45f, -0.01f)
                arcToRelative(2.55f, 2.55f, 0f, false, false, 0f, 3.53f)
                lineTo(5.76f, 9.9f)
                curveToRelative(0.15f, 0.15f, 0.38f, 0.15f, 0.53f, 0f)
                lineToRelative(3.51f, -3.6f)
                curveToRelative(0.95f, -0.98f, 0.95f, -2.56f, 0f, -3.54f)
                arcToRelative(2.4f, 2.4f, 0f, false, false, -3.46f, 0f)
                lineTo(6f, 3.08f)
                lineToRelative(-0.34f, -0.35f)
                close()
            }
        }.build()
        return _Heart12!!
    }

@Suppress("ObjectPropertyName")
private var _Heart12: ImageVector? = null
