package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Alert28: ImageVector
    get() {
        if (_Alert28 != null) {
            return _Alert28!!
        }
        _Alert28 = ImageVector.Builder(
            name = "Alert28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14f, 3f)
                arcToRelative(8.5f, 8.5f, 0f, false, true, 8.5f, 8.25f)
                verticalLineToRelative(4.86f)
                lineToRelative(1.41f, 3.65f)
                curveToRelative(0.04f, 0.1f, 0.07f, 0.2f, 0.08f, 0.3f)
                lineToRelative(0.01f, 0.16f)
                curveToRelative(0f, 0.66f, -0.5f, 1.2f, -1.15f, 1.27f)
                lineToRelative(-0.13f, 0.01f)
                horizontalLineTo(17.5f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -7f, 0.2f)
                verticalLineToRelative(-0.2f)
                horizontalLineTo(5.27f)
                arcToRelative(1.28f, 1.28f, 0f, false, true, -1.23f, -1.62f)
                lineToRelative(0.04f, -0.12f)
                lineTo(5.5f, 16.1f)
                verticalLineToRelative(-4.6f)
                curveTo(5.5f, 6.8f, 9.3f, 3f, 14f, 3f)
                close()
                moveToRelative(2f, 18.65f)
                verticalLineToRelative(-0.15f)
                horizontalLineToRelative(-4f)
                arcToRelative(2f, 2f, 0f, false, false, 4f, 0.15f)
                close()
                moveTo(14f, 4.5f)
                arcToRelative(7f, 7f, 0f, false, false, -7f, 6.76f)
                verticalLineToRelative(4.99f)
                curveToRelative(0f, 0.07f, 0f, 0.13f, -0.02f, 0.19f)
                lineToRelative(-0.03f, 0.09f)
                lineTo(5.6f, 20f)
                horizontalLineToRelative(16.8f)
                lineToRelative(-1.35f, -3.48f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.04f, -0.17f)
                verticalLineTo(11.5f)
                arcToRelative(7f, 7f, 0f, false, false, -7.01f, -7f)
                close()
            }
        }.build()
        return _Alert28!!
    }

@Suppress("ObjectPropertyName")
private var _Alert28: ImageVector? = null
