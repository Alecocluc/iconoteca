package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DocumentEdit24: ImageVector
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
                moveTo(6.25f, 3.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(15.5f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineToRelative(3.78f)
                curveToRelative(-0.1f, 0.55f, 0f, 1.07f, 0.27f, 1.5f)
                horizontalLineTo(6.25f)
                curveTo(5.01f, 22f, 4f, 21f, 4f, 19.75f)
                verticalLineTo(4.25f)
                curveTo(4f, 3.01f, 5f, 2f, 6.25f, 2f)
                horizontalLineToRelative(6.09f)
                curveToRelative(0.46f, 0f, 0.9f, 0.18f, 1.23f, 0.51f)
                lineToRelative(5.92f, 5.92f)
                curveToRelative(0.33f, 0.32f, 0.51f, 0.77f, 0.51f, 1.23f)
                verticalLineTo(10f)
                horizontalLineToRelative(-6f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(3.5f)
                horizontalLineTo(6.25f)
                close()
                moveToRelative(7.25f, 1.06f)
                verticalLineTo(8f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(3.44f)
                lineTo(13.5f, 4.56f)
                close()
                moveTo(19.71f, 11f)
                arcToRelative(2.28f, 2.28f, 0f, false, true, 1.62f, 3.9f)
                lineToRelative(-5.9f, 5.9f)
                curveToRelative(-0.35f, 0.35f, -0.78f, 0.6f, -1.25f, 0.71f)
                lineToRelative(-1.83f, 0.46f)
                curveToRelative(-0.8f, 0.2f, -1.52f, -0.52f, -1.32f, -1.32f)
                lineToRelative(0.46f, -1.83f)
                curveToRelative(0.12f, -0.47f, 0.36f, -0.9f, 0.7f, -1.25f)
                lineToRelative(5.9f, -5.9f)
                arcToRelative(2.28f, 2.28f, 0f, false, true, 1.62f, -0.67f)
                close()
            }
        }.build()
        return _DocumentEdit24!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentEdit24: ImageVector? = null
