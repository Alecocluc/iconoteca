package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Call32: ImageVector
    get() {
        if (_Call32 != null) {
            return _Call32!!
        }
        _Call32 = ImageVector.Builder(
            name = "Call32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(13.51f, 14.05f)
                lineToRelative(2.15f, -1.97f)
                arcToRelative(4f, 4f, 0f, false, false, 1.04f, -4.35f)
                lineToRelative(-0.92f, -2.45f)
                arcToRelative(3.83f, 3.83f, 0f, false, false, -4.7f, -2.32f)
                curveTo(7.63f, 4f, 5f, 7.2f, 5.81f, 10.99f)
                arcToRelative(31.8f, 31.8f, 0f, false, false, 9.55f, 16.48f)
                curveToRelative(2.86f, 2.6f, 6.96f, 1.96f, 9.6f, -0.5f)
                arcToRelative(3.8f, 3.8f, 0f, false, false, 0.34f, -5.2f)
                lineToRelative(-1.68f, -2.04f)
                arcToRelative(4f, 4f, 0f, false, false, -4.29f, -1.27f)
                lineToRelative(-2.77f, 0.87f)
                arcToRelative(13.3f, 13.3f, 0f, false, true, -1.88f, -2.44f)
                arcToRelative(12.53f, 12.53f, 0f, false, true, -1.18f, -2.84f)
                close()
            }
        }.build()
        return _Call32!!
    }

@Suppress("ObjectPropertyName")
private var _Call32: ImageVector? = null
