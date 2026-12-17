package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CloudArrowDown20: ImageVector
    get() {
        if (_CloudArrowDown20 != null) {
            return _CloudArrowDown20!!
        }
        _CloudArrowDown20 = ImageVector.Builder(
            name = "CloudArrowDown20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 2f)
                curveToRelative(2.82f, 0f, 4.41f, 1.92f, 4.65f, 4.25f)
                horizontalLineToRelative(0.07f)
                arcToRelative(3.33f, 3.33f, 0f, false, true, 3.27f, 3.66f)
                arcTo(5.74f, 5.74f, 0f, false, false, 7.77f, 13f)
                horizontalLineTo(5.28f)
                arcTo(3.33f, 3.33f, 0f, false, true, 2f, 9.62f)
                arcToRelative(3.33f, 3.33f, 0f, false, true, 3.28f, -3.37f)
                horizontalLineToRelative(0.07f)
                curveTo(5.6f, 3.9f, 7.18f, 2f, 10f, 2f)
                close()
                moveToRelative(3.5f, 16f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, 0f, -9f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 0f, 9f)
                close()
                moveToRelative(1.6f, -4.9f)
                lineTo(14f, 14.2f)
                verticalLineToRelative(-2.7f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineToRelative(2.7f)
                lineToRelative(-1.1f, -1.1f)
                arcToRelative(0.56f, 0.56f, 0f, true, false, -0.8f, 0.8f)
                lineToRelative(2f, 2f)
                curveToRelative(0.22f, 0.22f, 0.58f, 0.22f, 0.8f, 0f)
                lineToRelative(2f, -2f)
                arcToRelative(0.56f, 0.56f, 0f, true, false, -0.8f, -0.8f)
                close()
            }
        }.build()
        return _CloudArrowDown20!!
    }

@Suppress("ObjectPropertyName")
private var _CloudArrowDown20: ImageVector? = null
