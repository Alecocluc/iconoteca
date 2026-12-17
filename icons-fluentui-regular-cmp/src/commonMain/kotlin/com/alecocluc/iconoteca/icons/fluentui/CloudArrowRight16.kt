package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CloudArrowRight16: ImageVector
    get() {
        if (_CloudArrowRight16 != null) {
            return _CloudArrowRight16!!
        }
        _CloudArrowRight16 = ImageVector.Builder(
            name = "CloudArrowRight16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5f, 6f)
                arcToRelative(3f, 3f, 0f, false, true, 5.83f, -0.99f)
                curveToRelative(0.38f, 0.02f, 0.74f, 0.08f, 1.09f, 0.17f)
                arcToRelative(4f, 4f, 0f, false, false, -7.89f, 0.33f)
                arcTo(3.25f, 3.25f, 0f, false, false, 4.25f, 12f)
                horizontalLineToRelative(0.96f)
                curveToRelative(-0.1f, -0.32f, -0.16f, -0.66f, -0.19f, -1f)
                horizontalLineToRelative(-0.77f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, 0f, -4.5f)
                horizontalLineToRelative(0.25f)
                arcTo(0.5f, 0.5f, 0f, false, false, 5f, 6f)
                close()
                moveToRelative(5.5f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, 0f, 9f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 0f, -9f)
                close()
                moveToRelative(2.35f, 4.85f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.15f, -0.35f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.15f, -0.35f)
                lineToRelative(-2f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineTo(11.29f, 10f)
                horizontalLineTo(8.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(2.8f)
                lineToRelative(-1.15f, 1.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, 0.7f)
                lineToRelative(2f, -2f)
                close()
            }
        }.build()
        return _CloudArrowRight16!!
    }

@Suppress("ObjectPropertyName")
private var _CloudArrowRight16: ImageVector? = null
