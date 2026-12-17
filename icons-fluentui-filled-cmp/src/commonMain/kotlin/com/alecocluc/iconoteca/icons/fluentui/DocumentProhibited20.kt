package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DocumentProhibited20: ImageVector
    get() {
        if (_DocumentProhibited20 != null) {
            return _DocumentProhibited20!!
        }
        _DocumentProhibited20 = ImageVector.Builder(
            name = "DocumentProhibited20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 2f)
                verticalLineToRelative(4.5f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineTo(16f)
                verticalLineToRelative(8.5f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineTo(9.74f)
                arcTo(5.5f, 5.5f, 0f, false, false, 4f, 9.2f)
                verticalLineTo(3.5f)
                curveTo(4f, 2.67f, 4.67f, 2f, 5.5f, 2f)
                horizontalLineTo(10f)
                close()
                moveToRelative(1f, 0.25f)
                verticalLineTo(6.5f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(4.25f)
                lineTo(11f, 2.25f)
                close()
                moveToRelative(-8.68f, 9.07f)
                arcToRelative(4.5f, 4.5f, 0f, true, false, 6.36f, 6.36f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, -6.36f, -6.36f)
                close()
                moveToRelative(5.65f, 5.65f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -4.57f, 0.33f)
                lineToRelative(4.9f, -4.9f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -0.33f, 4.57f)
                close()
                moveTo(7.6f, 11.7f)
                lineToRelative(-4.9f, 4.9f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, 4.9f, -4.9f)
                close()
            }
        }.build()
        return _DocumentProhibited20!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentProhibited20: ImageVector? = null
