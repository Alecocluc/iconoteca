package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Premium12: ImageVector
    get() {
        if (_Premium12 != null) {
            return _Premium12!!
        }
        _Premium12 = ImageVector.Builder(
            name = "Premium12",
            defaultWidth = 12.dp,
            defaultHeight = 12.dp,
            viewportWidth = 12f,
            viewportHeight = 12f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 1f)
                horizontalLineToRelative(1.05f)
                lineTo(3f, 4f)
                horizontalLineTo(1.2f)
                lineToRelative(1.35f, -2.72f)
                arcTo(0.5f, 0.5f, 0f, false, true, 3f, 1f)
                close()
                moveTo(1.23f, 5f)
                lineToRelative(3.01f, 4.69f)
                lineTo(2.97f, 5f)
                horizontalLineTo(1.23f)
                close()
                moveTo(4f, 5f)
                lineToRelative(1.53f, 5.65f)
                arcToRelative(0.48f, 0.48f, 0f, false, false, 0.92f, 0f)
                lineTo(8f, 5f)
                horizontalLineTo(4f)
                close()
                moveToRelative(5.02f, 0f)
                lineTo(7.76f, 9.69f)
                lineTo(10.77f, 5f)
                horizontalLineTo(9.03f)
                close()
                moveToRelative(1.78f, -1f)
                horizontalLineTo(9f)
                lineTo(7.96f, 1f)
                horizontalLineTo(9f)
                curveToRelative(0.19f, 0f, 0.36f, 0.1f, 0.45f, 0.28f)
                lineTo(10.8f, 4f)
                close()
                moveTo(7.95f, 4f)
                horizontalLineToRelative(-3.9f)
                lineToRelative(1.06f, -3f)
                horizontalLineTo(6.9f)
                lineToRelative(1.05f, 3f)
                close()
            }
        }.build()
        return _Premium12!!
    }

@Suppress("ObjectPropertyName")
private var _Premium12: ImageVector? = null
