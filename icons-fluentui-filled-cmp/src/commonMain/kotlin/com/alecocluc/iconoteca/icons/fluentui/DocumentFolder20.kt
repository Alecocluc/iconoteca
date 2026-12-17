package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DocumentFolder20: ImageVector
    get() {
        if (_DocumentFolder20 != null) {
            return _DocumentFolder20!!
        }
        _DocumentFolder20 = ImageVector.Builder(
            name = "DocumentFolder20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 2f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(7f)
                horizontalLineToRelative(-0.88f)
                lineTo(9f, 6.88f)
                arcTo(3f, 3f, 0f, false, false, 6.88f, 6f)
                horizontalLineTo(5f)
                arcToRelative(3f, 3f, 0f, false, false, -1f, 0.17f)
                verticalLineTo(4f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(6f)
                close()
                moveToRelative(3f, 9f)
                arcToRelative(3f, 3f, 0f, false, true, 1f, 0.17f)
                verticalLineTo(6f)
                arcToRelative(2f, 2f, 0f, false, false, -1f, -1.73f)
                verticalLineTo(11f)
                close()
                moveTo(5f, 7f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(6.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 5.5f, 18f)
                horizontalLineToRelative(9f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineTo(14f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineToRelative(-1.88f)
                arcToRelative(1f, 1f, 0f, false, true, -0.7f, -0.3f)
                lineTo(8.28f, 7.6f)
                arcTo(2f, 2f, 0f, false, false, 6.88f, 7f)
                horizontalLineTo(5f)
                close()
            }
        }.build()
        return _DocumentFolder20!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentFolder20: ImageVector? = null
