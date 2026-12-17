package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.SaveMultiple20: ImageVector
    get() {
        if (_SaveMultiple20 != null) {
            return _SaveMultiple20!!
        }
        _SaveMultiple20 = ImageVector.Builder(
            name = "SaveMultiple20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 5.5f)
                verticalLineTo(3f)
                horizontalLineTo(5f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(8f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                verticalLineToRelative(-4.5f)
                curveTo(5f, 9.67f, 5.67f, 9f, 6.5f, 9f)
                horizontalLineToRelative(5f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineTo(15f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineTo(6.62f)
                arcToRelative(2f, 2f, 0f, false, false, -0.59f, -1.41f)
                lineTo(12.8f, 3.59f)
                arcTo(2f, 2f, 0f, false, false, 11.38f, 3f)
                horizontalLineTo(11f)
                verticalLineToRelative(2.5f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-2f)
                arcTo(1.5f, 1.5f, 0f, false, true, 6f, 5.5f)
                close()
                moveToRelative(1f, 0f)
                verticalLineTo(3f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                horizontalLineToRelative(-2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                close()
                moveToRelative(5f, 9.5f)
                horizontalLineTo(6f)
                verticalLineToRelative(-4.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(5f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineTo(15f)
                close()
                moveToRelative(-3.5f, 2f)
                curveToRelative(-0.95f, 0f, -1.82f, -0.38f, -2.45f, -1f)
                horizontalLineToRelative(7.45f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineTo(6.05f)
                curveToRelative(0.62f, 0.63f, 1f, 1.5f, 1f, 2.45f)
                verticalLineToRelative(5f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -3.5f, 3.5f)
                horizontalLineToRelative(-5f)
                close()
            }
        }.build()
        return _SaveMultiple20!!
    }

@Suppress("ObjectPropertyName")
private var _SaveMultiple20: ImageVector? = null
