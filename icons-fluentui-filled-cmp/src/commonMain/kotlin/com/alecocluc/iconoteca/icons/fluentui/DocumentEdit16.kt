package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DocumentEdit16: ImageVector
    get() {
        if (_DocumentEdit16 != null) {
            return _DocumentEdit16!!
        }
        _DocumentEdit16 = ImageVector.Builder(
            name = "DocumentEdit16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 1f)
                verticalLineToRelative(3.5f)
                curveTo(8f, 5.33f, 8.67f, 6f, 9.5f, 6f)
                horizontalLineTo(13f)
                verticalLineToRelative(1.04f)
                curveToRelative(-0.5f, 0.08f, -0.98f, 0.32f, -1.37f, 0.7f)
                lineToRelative(-4.29f, 4.3f)
                curveToRelative(-0.48f, 0.48f, -0.83f, 1.08f, -1f, 1.75f)
                lineToRelative(-0.3f, 1.2f)
                horizontalLineTo(4.5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 3f, 13.5f)
                verticalLineTo(2.5f)
                curveTo(3f, 1.67f, 3.67f, 1f, 4.5f, 1f)
                horizontalLineTo(8f)
                close()
                moveToRelative(5f, 7.06f)
                curveToRelative(-0.24f, 0.07f, -0.47f, 0.2f, -0.66f, 0.4f)
                lineToRelative(-4.3f, 4.28f)
                curveToRelative(-0.35f, 0.36f, -0.6f, 0.8f, -0.72f, 1.3f)
                lineToRelative(-0.3f, 1.2f)
                arcToRelative(0.6f, 0.6f, 0f, false, false, 0.73f, 0.74f)
                lineToRelative(1.22f, -0.3f)
                curveToRelative(0.48f, -0.12f, 0.93f, -0.38f, 1.29f, -0.73f)
                lineToRelative(4.28f, -4.29f)
                arcTo(1.56f, 1.56f, 0f, false, false, 13f, 8.06f)
                close()
                moveTo(9f, 1.25f)
                verticalLineTo(4.5f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(3.25f)
                lineTo(9f, 1.25f)
                close()
            }
        }.build()
        return _DocumentEdit16!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentEdit16: ImageVector? = null
