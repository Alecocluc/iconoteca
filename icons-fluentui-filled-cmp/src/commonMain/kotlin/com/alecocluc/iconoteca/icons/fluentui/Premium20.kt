package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Premium20: ImageVector
    get() {
        if (_Premium20 != null) {
            return _Premium20!!
        }
        _Premium20 = ImageVector.Builder(
            name = "Premium20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.5f, 2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.66f, 0.39f)
                lineToRelative(-2.75f, 5f)
                curveToRelative(-0.15f, 0.27f, -0.11f, 0.6f, 0.08f, 0.84f)
                lineToRelative(7.25f, 8.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.16f, 0f)
                lineToRelative(7.25f, -8.75f)
                curveToRelative(0.2f, -0.24f, 0.23f, -0.57f, 0.08f, -0.84f)
                lineToRelative(-2.75f, -5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.66f, -0.39f)
                horizontalLineToRelative(-9f)
                close()
                moveTo(4.16f, 7.5f)
                lineToRelative(1.78f, -3.25f)
                horizontalLineToRelative(1.5f)
                lineTo(6.31f, 7.5f)
                horizontalLineTo(4.16f)
                close()
                moveTo(6.14f, 9f)
                lineToRelative(1.93f, 4.75f)
                lineTo(4.14f, 9f)
                horizontalLineToRelative(2f)
                close()
                moveTo(10f, 14.48f)
                lineTo(7.76f, 9f)
                horizontalLineToRelative(4.39f)
                lineToRelative(-2.16f, 5.48f)
                close()
                moveTo(7.89f, 7.5f)
                lineToRelative(1.14f, -3.25f)
                horizontalLineToRelative(1.95f)
                lineToRelative(1.2f, 3.25f)
                horizontalLineTo(7.88f)
                close()
                moveToRelative(5.88f, 0f)
                lineToRelative(-1.2f, -3.25f)
                horizontalLineToRelative(1.49f)
                lineToRelative(1.78f, 3.25f)
                horizontalLineToRelative(-2.07f)
                close()
                moveToRelative(0f, 1.5f)
                horizontalLineToRelative(2.1f)
                lineToRelative(-4.01f, 4.83f)
                lineTo(13.76f, 9f)
                close()
            }
        }.build()
        return _Premium20!!
    }

@Suppress("ObjectPropertyName")
private var _Premium20: ImageVector? = null
