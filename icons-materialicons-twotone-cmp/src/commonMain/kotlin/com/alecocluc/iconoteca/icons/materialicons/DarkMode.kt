package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.DarkMode: ImageVector
    get() {
        if (_DarkMode != null) {
            return _DarkMode!!
        }
        _DarkMode = ImageVector.Builder(
            name = "DarkMode",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(9.37f, 5.51f)
                arcTo(7.35f, 7.35f, 0f, false, false, 9.1f, 7.5f)
                curveToRelative(0f, 4.08f, 3.32f, 7.4f, 7.4f, 7.4f)
                curveToRelative(0.68f, 0f, 1.35f, -0.09f, 1.99f, -0.27f)
                arcTo(7.014f, 7.014f, 0f, false, true, 12f, 19f)
                curveToRelative(-3.86f, 0f, -7f, -3.14f, -7f, -7f)
                curveToRelative(0f, -2.93f, 1.81f, -5.45f, 4.37f, -6.49f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.37f, 5.51f)
                arcTo(7.35f, 7.35f, 0f, false, false, 9.1f, 7.5f)
                curveToRelative(0f, 4.08f, 3.32f, 7.4f, 7.4f, 7.4f)
                curveToRelative(0.68f, 0f, 1.35f, -0.09f, 1.99f, -0.27f)
                arcTo(7.014f, 7.014f, 0f, false, true, 12f, 19f)
                curveToRelative(-3.86f, 0f, -7f, -3.14f, -7f, -7f)
                curveToRelative(0f, -2.93f, 1.81f, -5.45f, 4.37f, -6.49f)
                close()
                moveTo(12f, 3f)
                arcToRelative(9f, 9f, 0f, true, false, 9f, 9f)
                curveToRelative(0f, -0.46f, -0.04f, -0.92f, -0.1f, -1.36f)
                arcToRelative(5.389f, 5.389f, 0f, false, true, -4.4f, 2.26f)
                arcToRelative(5.403f, 5.403f, 0f, false, true, -3.14f, -9.8f)
                curveToRelative(-0.44f, -0.06f, -0.9f, -0.1f, -1.36f, -0.1f)
                close()
            }
        }.build()
        return _DarkMode!!
    }

@Suppress("ObjectPropertyName")
private var _DarkMode: ImageVector? = null
