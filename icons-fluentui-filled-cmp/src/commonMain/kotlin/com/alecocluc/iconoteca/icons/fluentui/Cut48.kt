package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Cut48: ImageVector
    get() {
        if (_Cut48 != null) {
            return _Cut48!!
        }
        _Cut48 = ImageVector.Builder(
            name = "Cut48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.66f, 4.25f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 2f, 0.29f)
                lineToRelative(0.09f, 0.12f)
                lineToRelative(16.11f, 23.98f)
                arcToRelative(8f, 8f, 0f, true, true, -2.49f, 1.68f)
                lineTo(24f, 23.8f)
                lineToRelative(-4.37f, 6.5f)
                arcToRelative(8f, 8f, 0f, true, true, -2.49f, -1.68f)
                lineToRelative(5.05f, -7.51f)
                lineToRelative(-9.94f, -14.78f)
                lineToRelative(-0.07f, -0.14f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0.48f, -1.95f)
                close()
                moveTo(14f, 31f)
                arcToRelative(5f, 5f, 0f, true, false, 3.03f, 1.03f)
                lineToRelative(-0.24f, -0.18f)
                arcTo(4.97f, 4.97f, 0f, false, false, 14f, 31f)
                close()
                moveToRelative(20f, 0f)
                curveToRelative(-1.03f, 0f, -2f, 0.31f, -2.79f, 0.85f)
                lineToRelative(-0.24f, 0.18f)
                arcTo(4.99f, 4.99f, 0f, true, false, 34f, 31f)
                close()
                moveToRelative(-0.65f, -26.46f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 2.47f, 1.67f)
                lineToRelative(-0.07f, 0.13f)
                lineTo(27f, 19.33f)
                lineToRelative(-1.8f, -2.69f)
                lineToRelative(8.04f, -11.98f)
                lineToRelative(0.1f, -0.12f)
                close()
            }
        }.build()
        return _Cut48!!
    }

@Suppress("ObjectPropertyName")
private var _Cut48: ImageVector? = null
