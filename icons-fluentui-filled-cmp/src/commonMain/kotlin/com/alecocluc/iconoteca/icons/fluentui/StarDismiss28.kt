package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.StarDismiss28: ImageVector
    get() {
        if (_StarDismiss28 != null) {
            return _StarDismiss28!!
        }
        _StarDismiss28 = ImageVector.Builder(
            name = "StarDismiss28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.7f, 3.9f)
                arcToRelative(1.45f, 1.45f, 0f, false, true, 2.6f, 0f)
                lineTo(18f, 9.37f)
                lineToRelative(6.01f, 0.87f)
                arcToRelative(1.45f, 1.45f, 0f, false, true, 0.8f, 2.48f)
                lineToRelative(-1.06f, 1.03f)
                arcToRelative(7.5f, 7.5f, 0f, false, false, -10.59f, 8.34f)
                lineToRelative(-4.54f, 2.4f)
                arcToRelative(1.45f, 1.45f, 0f, false, true, -2.1f, -1.53f)
                lineToRelative(1.02f, -6f)
                lineToRelative(-4.35f, -4.24f)
                curveToRelative(-0.86f, -0.84f, -0.39f, -2.3f, 0.8f, -2.48f)
                lineToRelative(6.02f, -0.87f)
                lineToRelative(2.7f, -5.45f)
                close()
                moveTo(27f, 20.5f)
                arcToRelative(6.5f, 6.5f, 0f, true, true, -13f, 0f)
                arcToRelative(6.5f, 6.5f, 0f, false, true, 13f, 0f)
                close()
                moveToRelative(-9.15f, -3.35f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineToRelative(2.64f, 2.65f)
                lineToRelative(-2.64f, 2.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, 0.7f)
                lineToRelative(2.65f, -2.64f)
                lineToRelative(2.65f, 2.64f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineToRelative(-2.64f, -2.65f)
                lineToRelative(2.64f, -2.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, -0.7f)
                lineToRelative(-2.65f, 2.64f)
                lineToRelative(-2.65f, -2.64f)
                close()
            }
        }.build()
        return _StarDismiss28!!
    }

@Suppress("ObjectPropertyName")
private var _StarDismiss28: ImageVector? = null
