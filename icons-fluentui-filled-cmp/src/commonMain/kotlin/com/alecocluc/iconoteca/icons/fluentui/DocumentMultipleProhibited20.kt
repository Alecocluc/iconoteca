package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DocumentMultipleProhibited20: ImageVector
    get() {
        if (_DocumentMultipleProhibited20 != null) {
            return _DocumentMultipleProhibited20!!
        }
        _DocumentMultipleProhibited20 = ImageVector.Builder(
            name = "DocumentMultipleProhibited20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11f, 2f)
                verticalLineToRelative(4.5f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineTo(17f)
                verticalLineToRelative(6.5f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-4.7f)
                arcTo(5.5f, 5.5f, 0f, false, false, 6f, 9.02f)
                verticalLineTo(3.5f)
                curveTo(6f, 2.67f, 6.67f, 2f, 7.5f, 2f)
                horizontalLineTo(11f)
                close()
                moveTo(5f, 9.02f)
                verticalLineTo(4f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(4.2f)
                curveToRelative(0.32f, -0.08f, 0.66f, -0.15f, 1f, -0.18f)
                close()
                moveTo(10.4f, 17f)
                curveToRelative(-0.18f, 0.36f, -0.4f, 0.7f, -0.66f, 1f)
                horizontalLineTo(14f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                horizontalLineToRelative(-4.6f)
                close()
                moveTo(12f, 2.25f)
                verticalLineTo(6.5f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(4.25f)
                lineTo(12f, 2.25f)
                close()
                moveTo(1f, 14.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, false, 9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, -9f, 0f)
                close()
                moveToRelative(2.4f, 2.8f)
                lineToRelative(4.9f, -4.9f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -4.9f, 4.9f)
                close()
                moveToRelative(-0.7f, -0.7f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, 4.9f, -4.9f)
                lineToRelative(-4.9f, 4.9f)
                close()
            }
        }.build()
        return _DocumentMultipleProhibited20!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentMultipleProhibited20: ImageVector? = null
