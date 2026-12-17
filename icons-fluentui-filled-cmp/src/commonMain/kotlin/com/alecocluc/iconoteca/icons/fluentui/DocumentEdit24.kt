package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DocumentEdit24: ImageVector
    get() {
        if (_DocumentEdit24 != null) {
            return _DocumentEdit24!!
        }
        _DocumentEdit24 = ImageVector.Builder(
            name = "DocumentEdit24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 2f)
                verticalLineToRelative(6f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(4.92f)
                arcToRelative(4.3f, 4.3f, 0f, false, false, -1.56f, 0.97f)
                lineToRelative(-6.05f, 6.1f)
                curveToRelative(-0.35f, 0.35f, -0.6f, 0.79f, -0.73f, 1.27f)
                lineToRelative(-0.52f, 2.03f)
                curveToRelative(-0.16f, 0.6f, -0.04f, 1.17f, 0.24f, 1.63f)
                horizontalLineTo(5.5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 4f, 20.5f)
                verticalLineToRelative(-17f)
                curveTo(4f, 2.67f, 4.67f, 2f, 5.5f, 2f)
                horizontalLineTo(12f)
                close()
                moveToRelative(1.5f, 0.5f)
                verticalLineTo(8f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(5.5f)
                lineToRelative(-6f, -6f)
                close()
                moveToRelative(-1.3f, 15.07f)
                lineToRelative(5.9f, -5.9f)
                arcToRelative(2.29f, 2.29f, 0f, true, true, 3.23f, 3.23f)
                lineToRelative(-5.9f, 5.9f)
                curveToRelative(-0.35f, 0.35f, -0.78f, 0.6f, -1.25f, 0.71f)
                lineToRelative(-1.83f, 0.46f)
                curveToRelative(-0.8f, 0.2f, -1.52f, -0.52f, -1.32f, -1.32f)
                lineToRelative(0.46f, -1.83f)
                curveToRelative(0.12f, -0.47f, 0.36f, -0.9f, 0.7f, -1.25f)
                close()
            }
        }.build()
        return _DocumentEdit24!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentEdit24: ImageVector? = null
