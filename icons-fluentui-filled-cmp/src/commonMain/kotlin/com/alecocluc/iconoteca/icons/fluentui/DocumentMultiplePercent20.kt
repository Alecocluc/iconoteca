package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DocumentMultiplePercent20: ImageVector
    get() {
        if (_DocumentMultiplePercent20 != null) {
            return _DocumentMultiplePercent20!!
        }
        _DocumentMultiplePercent20 = ImageVector.Builder(
            name = "DocumentMultiplePercent20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.5f, 10f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, 0f, 9f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 0f, -9f)
                close()
                moveToRelative(9.5f, 7f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineTo(9.74f)
                curveToRelative(0.26f, -0.3f, 0.48f, -0.64f, 0.66f, -1f)
                horizontalLineTo(15f)
                close()
                moveToRelative(-7.5f, -2f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -2f)
                close()
                moveToRelative(0.35f, -2.85f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0f)
                lineToRelative(-4f, 4f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.7f, 0.7f)
                lineToRelative(4f, -4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.7f)
                close()
                moveTo(11f, 6.5f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineTo(17f)
                verticalLineToRelative(6.5f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-4.7f)
                arcTo(5.5f, 5.5f, 0f, false, false, 6f, 9.02f)
                verticalLineTo(3.5f)
                curveTo(6f, 2.67f, 6.67f, 2f, 7.5f, 2f)
                horizontalLineTo(11f)
                verticalLineToRelative(4.5f)
                close()
                moveTo(3.5f, 12f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -2f)
                close()
                moveTo(5f, 9.02f)
                curveToRelative(-0.34f, 0.03f, -0.68f, 0.1f, -1f, 0.19f)
                verticalLineTo(5f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                verticalLineToRelative(5.02f)
                close()
                moveTo(16.75f, 7f)
                horizontalLineTo(12.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineTo(2.25f)
                lineTo(16.75f, 7f)
                close()
            }
        }.build()
        return _DocumentMultiplePercent20!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentMultiplePercent20: ImageVector? = null
