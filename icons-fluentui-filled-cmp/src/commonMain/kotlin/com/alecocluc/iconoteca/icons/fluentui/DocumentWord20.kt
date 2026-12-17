package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DocumentWord20: ImageVector
    get() {
        if (_DocumentWord20 != null) {
            return _DocumentWord20!!
        }
        _DocumentWord20 = ImageVector.Builder(
            name = "DocumentWord20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 9f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(5f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(3f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineToRelative(-5f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(5f)
                close()
                moveToRelative(2f, -2.5f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineTo(16f)
                verticalLineToRelative(8.5f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-4.27f)
                curveToRelative(0.48f, -0.53f, 0.77f, -1.23f, 0.77f, -2f)
                verticalLineToRelative(-5f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, -3f)
                horizontalLineTo(4f)
                verticalLineTo(3.5f)
                curveTo(4f, 2.67f, 4.67f, 2f, 5.5f, 2f)
                horizontalLineTo(10f)
                verticalLineToRelative(4.5f)
                close()
                moveTo(7.42f, 11f)
                lineToRelative(-0.62f, 3.3f)
                lineToRelative(-0.66f, -3.3f)
                horizontalLineToRelative(-1.3f)
                lineToRelative(-0.64f, 3.3f)
                lineToRelative(-0.64f, -3.3f)
                horizontalLineTo(2.5f)
                lineToRelative(1.04f, 5f)
                horizontalLineToRelative(1.3f)
                lineToRelative(0.66f, -3f)
                lineToRelative(0.64f, 3f)
                horizontalLineToRelative(1.28f)
                lineToRelative(1.08f, -5f)
                horizontalLineTo(7.42f)
                close()
                moveToRelative(8.33f, -4f)
                horizontalLineTo(11.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineTo(2.25f)
                lineTo(15.75f, 7f)
                close()
            }
        }.build()
        return _DocumentWord20!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentWord20: ImageVector? = null
