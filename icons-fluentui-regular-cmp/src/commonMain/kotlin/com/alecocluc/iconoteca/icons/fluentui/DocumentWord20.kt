package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DocumentWord20: ImageVector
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
                moveToRelative(2.59f, -7f)
                curveToRelative(0.4f, 0f, 0.78f, 0.16f, 1.06f, 0.44f)
                lineToRelative(3.91f, 3.91f)
                curveToRelative(0.28f, 0.28f, 0.44f, 0.67f, 0.44f, 1.06f)
                verticalLineTo(16f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineToRelative(-3.77f)
                arcToRelative(3f, 3f, 0f, false, false, 0.6f, -1f)
                horizontalLineTo(14f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineTo(8f)
                horizontalLineToRelative(-3.5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 10f, 6.5f)
                verticalLineTo(3f)
                horizontalLineTo(6f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(4f)
                horizontalLineTo(4f)
                verticalLineTo(4f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(4.59f)
                close()
                moveToRelative(-3.17f, 9f)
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
                moveTo(11f, 6.5f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(3.3f)
                lineTo(11f, 3.2f)
                verticalLineToRelative(3.3f)
                close()
            }
        }.build()
        return _DocumentWord20!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentWord20: ImageVector? = null
