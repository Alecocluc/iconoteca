package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DocumentFolder16: ImageVector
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
                moveTo(13f, 10.09f)
                curveToRelative(0.58f, 0.2f, 1f, 0.76f, 1f, 1.41f)
                verticalLineToRelative(0.5f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(4f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(6.5f)
                curveToRelative(0f, -0.65f, 0.42f, -1.2f, 1f, -1.41f)
                verticalLineTo(3.5f)
                curveTo(3f, 2.67f, 3.67f, 2f, 4.5f, 2f)
                horizontalLineToRelative(5f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineTo(10f)
                horizontalLineToRelative(1f)
                verticalLineTo(4.09f)
                curveToRelative(0.58f, 0.2f, 1f, 0.76f, 1f, 1.41f)
                verticalLineToRelative(4.59f)
                close()
                moveToRelative(-3f, -0.8f)
                verticalLineTo(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                horizontalLineToRelative(-5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineTo(5f)
                horizontalLineToRelative(1.09f)
                curveToRelative(0.4f, 0f, 0.78f, 0.16f, 1.06f, 0.44f)
                lineTo(10f, 9.29f)
                close()
                moveTo(3f, 6.5f)
                verticalLineTo(12f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(8f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineToRelative(-0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                horizontalLineToRelative(-1.59f)
                curveToRelative(-0.4f, 0f, -0.78f, -0.16f, -1.06f, -0.44f)
                lineTo(5.44f, 6.15f)
                arcTo(0.5f, 0.5f, 0f, false, false, 5.09f, 6f)
                horizontalLineTo(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                close()
            }
        }.build()
        return _DocumentFolder16!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentFolder16: ImageVector? = null
