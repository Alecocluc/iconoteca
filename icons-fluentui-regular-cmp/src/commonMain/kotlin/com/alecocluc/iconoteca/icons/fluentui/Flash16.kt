package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Flash16: ImageVector
    get() {
        if (_Flash16 != null) {
            return _Flash16!!
        }
        _Flash16 = ImageVector.Builder(
            name = "Flash16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.91f, 1.71f)
                arcTo(1f, 1f, 0f, false, true, 5.87f, 1f)
                horizontalLineToRelative(4.4f)
                arcToRelative(1f, 1f, 0f, false, true, 0.94f, 1.35f)
                lineTo(10.22f, 5f)
                horizontalLineToRelative(2.03f)
                curveToRelative(0.63f, 0f, 0.98f, 0.73f, 0.59f, 1.22f)
                lineToRelative(-6.6f, 8.3f)
                curveToRelative(-0.86f, 1.07f, -2.57f, 0.18f, -2.19f, -1.13f)
                lineTo(5.33f, 9f)
                horizontalLineTo(3.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.72f, -0.96f)
                lineTo(4.91f, 1.7f)
                close()
                moveToRelative(5.37f, 0.29f)
                horizontalLineToRelative(-4.4f)
                lineToRelative(-1.8f, 6f)
                horizontalLineTo(6f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.48f, 0.64f)
                lineToRelative(-1.47f, 5.03f)
                arcToRelative(0.23f, 0.23f, 0f, false, false, 0.01f, 0.17f)
                curveToRelative(0.02f, 0.05f, 0.06f, 0.1f, 0.12f, 0.12f)
                curveToRelative(0.05f, 0.03f, 0.11f, 0.04f, 0.16f, 0.03f)
                curveToRelative(0.04f, 0f, 0.1f, -0.03f, 0.15f, -0.1f)
                lineTo(11.73f, 6f)
                horizontalLineTo(9.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.47f, -0.68f)
                lineTo(10.28f, 2f)
                close()
            }
        }.build()
        return _Flash16!!
    }

@Suppress("ObjectPropertyName")
private var _Flash16: ImageVector? = null
