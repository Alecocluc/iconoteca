package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DocumentCopy20: ImageVector
    get() {
        if (_DocumentCopy20 != null) {
            return _DocumentCopy20!!
        }
        _DocumentCopy20 = ImageVector.Builder(
            name = "DocumentCopy20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11f, 6.5f)
                verticalLineTo(2f)
                horizontalLineTo(7.5f)
                curveTo(6.67f, 2f, 6f, 2.67f, 6f, 3.5f)
                verticalLineToRelative(11f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(8f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineTo(8f)
                horizontalLineToRelative(-4.5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 11f, 6.5f)
                close()
                moveToRelative(1f, 0f)
                verticalLineTo(2.25f)
                lineTo(16.75f, 7f)
                horizontalLineTo(12.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                close()
                moveTo(4f, 5f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                verticalLineToRelative(10.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 7.5f, 17f)
                horizontalLineTo(15f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineTo(7.55f)
                arcTo(3.55f, 3.55f, 0f, false, true, 4f, 14.45f)
                verticalLineTo(5f)
                close()
            }
        }.build()
        return _DocumentCopy20!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentCopy20: ImageVector? = null
