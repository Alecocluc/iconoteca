package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Premium12: ImageVector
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
                moveTo(6.99f, 1f)
                horizontalLineTo(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.45f, 0.28f)
                lineToRelative(-1.5f, 3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.05f, 0.52f)
                lineToRelative(4.5f, 6f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.58f, 0.17f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.23f, -0.18f)
                lineTo(10.9f, 4.8f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.05f, -0.52f)
                lineToRelative(-1.5f, -3f)
                arcTo(0.5f, 0.5f, 0f, false, false, 9f, 1f)
                horizontalLineTo(6.99f)
                close()
                moveToRelative(-0.35f, 1f)
                lineToRelative(0.67f, 2f)
                horizontalLineTo(4.69f)
                lineToRelative(0.67f, -2f)
                horizontalLineToRelative(1.28f)
                close()
                moveToRelative(1.72f, 2f)
                lineToRelative(-0.67f, -2f)
                horizontalLineToRelative(1f)
                lineToRelative(1f, 2f)
                horizontalLineTo(8.36f)
                close()
                moveTo(7.31f, 5f)
                lineTo(6f, 8.92f)
                lineTo(4.7f, 5f)
                horizontalLineToRelative(2.6f)
                close()
                moveToRelative(0.14f, 2.74f)
                lineTo(8.36f, 5f)
                horizontalLineTo(9.5f)
                lineTo(7.45f, 7.74f)
                close()
                moveToRelative(-2.9f, 0f)
                lineTo(2.5f, 5f)
                horizontalLineToRelative(1.14f)
                lineToRelative(0.91f, 2.74f)
                close()
                moveTo(3.64f, 4f)
                horizontalLineTo(2.31f)
                lineToRelative(1f, -2f)
                horizontalLineToRelative(1f)
                lineToRelative(-0.67f, 2f)
                close()
            }
        }.build()
        return _Premium12!!
    }

@Suppress("ObjectPropertyName")
private var _Premium12: ImageVector? = null
