package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DocumentEdit20: ImageVector
    get() {
        if (_DocumentEdit20 != null) {
            return _DocumentEdit20!!
        }
        _DocumentEdit20 = ImageVector.Builder(
            name = "DocumentEdit20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 6.5f)
                verticalLineTo(2f)
                horizontalLineTo(5.5f)
                curveTo(4.67f, 2f, 4f, 2.67f, 4f, 3.5f)
                verticalLineToRelative(13f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(2.72f)
                arcToRelative(1.86f, 1.86f, 0f, false, true, -0.16f, -1.35f)
                lineToRelative(0.37f, -1.5f)
                arcToRelative(3.2f, 3.2f, 0f, false, true, 0.84f, -1.48f)
                lineToRelative(4.83f, -4.83f)
                curveToRelative(0.53f, -0.53f, 1.21f, -0.8f, 1.9f, -0.84f)
                horizontalLineToRelative(-4.5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 10f, 6.5f)
                close()
                moveToRelative(1f, 0f)
                verticalLineTo(2.25f)
                lineTo(15.75f, 7f)
                horizontalLineTo(11.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                close()
                moveToRelative(6.45f, 3.05f)
                arcToRelative(1.87f, 1.87f, 0f, false, false, -2.64f, 0f)
                lineToRelative(-4.83f, 4.83f)
                arcToRelative(2.2f, 2.2f, 0f, false, false, -0.58f, 1.02f)
                lineToRelative(-0.37f, 1.5f)
                arcToRelative(0.89f, 0.89f, 0f, false, false, 1.08f, 1.07f)
                lineToRelative(1.5f, -0.37f)
                curveToRelative(0.38f, -0.1f, 0.73f, -0.3f, 1.01f, -0.58f)
                lineToRelative(4.83f, -4.83f)
                curveToRelative(0.73f, -0.73f, 0.73f, -1.91f, 0f, -2.64f)
                close()
            }
        }.build()
        return _DocumentEdit20!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentEdit20: ImageVector? = null
