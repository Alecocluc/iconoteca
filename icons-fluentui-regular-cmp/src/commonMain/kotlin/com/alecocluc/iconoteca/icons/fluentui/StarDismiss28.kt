package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.StarDismiss28: ImageVector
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
                arcToRelative(7.44f, 7.44f, 0f, false, false, -1.58f, -0.55f)
                lineToRelative(1.52f, -1.49f)
                lineToRelative(-5.94f, -0.86f)
                arcToRelative(1.45f, 1.45f, 0f, false, true, -1.1f, -0.8f)
                lineTo(14f, 4.67f)
                lineToRelative(-2.66f, 5.39f)
                curveToRelative(-0.2f, 0.43f, -0.62f, 0.72f, -1.09f, 0.8f)
                lineToRelative(-5.94f, 0.85f)
                lineToRelative(4.3f, 4.2f)
                curveToRelative(0.34f, 0.33f, 0.5f, 0.8f, 0.42f, 1.28f)
                lineTo(8f, 23.1f)
                lineTo(13f, 20.48f)
                verticalLineToRelative(0.02f)
                curveToRelative(0f, 0.54f, 0.06f, 1.07f, 0.17f, 1.58f)
                lineToRelative(-4.55f, 2.4f)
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
