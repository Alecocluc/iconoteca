package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DocumentFolder16: ImageVector
    get() {
        if (_DocumentFolder16 != null) {
            return _DocumentFolder16!!
        }
        _DocumentFolder16 = ImageVector.Builder(
            name = "DocumentFolder16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.5f, 9f)
                horizontalLineTo(12f)
                verticalLineTo(4.09f)
                curveToRelative(0.58f, 0.2f, 1f, 0.76f, 1f, 1.41f)
                verticalLineToRelative(3.55f)
                arcToRelative(2.51f, 2.51f, 0f, false, false, -0.5f, -0.05f)
                close()
                moveTo(6.85f, 4.73f)
                lineTo(11f, 8.88f)
                verticalLineTo(3.5f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-5f)
                curveTo(3.67f, 2f, 3f, 2.67f, 3f, 3.5f)
                verticalLineToRelative(0.55f)
                curveToRelative(0.16f, -0.03f, 0.33f, -0.05f, 0.5f, -0.05f)
                horizontalLineToRelative(1.59f)
                curveToRelative(0.66f, 0f, 1.3f, 0.26f, 1.76f, 0.73f)
                close()
                moveTo(3.5f, 5f)
                curveTo(2.67f, 5f, 2f, 5.67f, 2f, 6.5f)
                verticalLineTo(12f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(8f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineToRelative(-0.5f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-1.59f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.35f, -0.15f)
                lineTo(6.15f, 5.44f)
                arcTo(1.5f, 1.5f, 0f, false, false, 5.09f, 5f)
                horizontalLineTo(3.5f)
                close()
            }
        }.build()
        return _DocumentFolder16!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentFolder16: ImageVector? = null
