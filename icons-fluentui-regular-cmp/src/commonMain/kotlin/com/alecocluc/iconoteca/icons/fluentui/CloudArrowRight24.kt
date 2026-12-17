package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CloudArrowRight24: ImageVector
    get() {
        if (_CloudArrowRight24 != null) {
            return _CloudArrowRight24!!
        }
        _CloudArrowRight24 = ImageVector.Builder(
            name = "CloudArrowRight24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.5f, 8.79f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 9f, 0f)
                curveToRelative(0.01f, 0.4f, 0.34f, 0.71f, 0.74f, 0.71f)
                horizontalLineToRelative(0.26f)
                arcToRelative(3f, 3f, 0f, false, true, 2.67f, 1.64f)
                curveToRelative(0.72f, 0.49f, 1.33f, 1.12f, 1.8f, 1.85f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, -4.05f, -4.97f)
                arcToRelative(6f, 6f, 0f, false, false, -11.84f, 0f)
                arcTo(4.5f, 4.5f, 0f, false, false, 6.5f, 17f)
                horizontalLineToRelative(3.52f)
                arcToRelative(6.62f, 6.62f, 0f, false, true, 0.06f, -1.5f)
                horizontalLineTo(6.5f)
                arcToRelative(3f, 3f, 0f, true, true, 0f, -6f)
                horizontalLineToRelative(0.26f)
                curveToRelative(0.4f, 0f, 0.73f, -0.31f, 0.75f, -0.71f)
                close()
                moveToRelative(9f, 2.21f)
                arcToRelative(5.5f, 5.5f, 0f, true, true, 0f, 11f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 0f, -11f)
                close()
                moveToRelative(-3f, 5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(4.8f)
                lineToRelative(-1.65f, 1.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, 0.7f)
                lineToRelative(2.5f, -2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.7f)
                lineToRelative(-2.5f, -2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineTo(18.29f, 16f)
                horizontalLineTo(13.5f)
                close()
            }
        }.build()
        return _CloudArrowRight24!!
    }

@Suppress("ObjectPropertyName")
private var _CloudArrowRight24: ImageVector? = null
