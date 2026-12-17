package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DocumentProhibited20: ImageVector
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
                moveTo(4f, 4f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(4.59f)
                curveToRelative(0.4f, 0f, 0.78f, 0.16f, 1.06f, 0.44f)
                lineToRelative(3.91f, 3.91f)
                curveToRelative(0.28f, 0.28f, 0.44f, 0.67f, 0.44f, 1.06f)
                verticalLineTo(16f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(9.74f)
                curveToRelative(0.26f, -0.3f, 0.48f, -0.64f, 0.66f, -1f)
                horizontalLineTo(14f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineTo(8f)
                horizontalLineToRelative(-3.5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 10f, 6.5f)
                verticalLineTo(3f)
                horizontalLineTo(6f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(5.02f)
                curveToRelative(-0.34f, 0.03f, -0.68f, 0.1f, -1f, 0.19f)
                verticalLineTo(4f)
                close()
                moveToRelative(7f, -0.8f)
                verticalLineToRelative(3.3f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(3.3f)
                lineTo(11f, 3.2f)
                close()
                moveTo(8.68f, 17.69f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -6.36f, -6.36f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 6.36f, 6.36f)
                close()
                moveTo(3.4f, 17.3f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 4.9f, -4.9f)
                lineToRelative(-4.9f, 4.9f)
                close()
                moveToRelative(-0.7f, -0.7f)
                lineToRelative(4.9f, -4.9f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, -4.9f, 4.9f)
                close()
            }
        }.build()
        return _DocumentProhibited20!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentProhibited20: ImageVector? = null
