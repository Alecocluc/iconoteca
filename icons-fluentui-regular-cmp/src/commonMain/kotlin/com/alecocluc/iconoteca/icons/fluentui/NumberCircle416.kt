package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.NumberCircle416: ImageVector
    get() {
        if (_NumberCircle416 != null) {
            return _NumberCircle416!!
        }
        _NumberCircle416 = ImageVector.Builder(
            name = "NumberCircle416",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 8f)
                arcToRelative(6f, 6f, 0f, true, true, 12f, 0f)
                arcTo(6f, 6f, 0f, false, true, 2f, 8f)
                close()
                moveToRelative(6f, -7f)
                arcToRelative(7f, 7f, 0f, true, false, 0f, 14f)
                arcTo(7f, 7f, 0f, false, false, 8f, 1f)
                close()
                moveToRelative(1f, 4.38f)
                curveToRelative(0f, -0.76f, -0.99f, -1.04f, -1.39f, -0.4f)
                lineToRelative(-2.54f, 4.1f)
                arcToRelative(0.6f, 0.6f, 0f, false, false, 0.51f, 0.92f)
                horizontalLineTo(8f)
                verticalLineToRelative(1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineToRelative(-1f)
                horizontalLineToRelative(0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(9f)
                verticalLineTo(5.38f)
                close()
                moveToRelative(-1f, 0.88f)
                verticalLineTo(9f)
                horizontalLineTo(6.3f)
                lineTo(8f, 6.26f)
                close()
            }
        }.build()
        return _NumberCircle416!!
    }

@Suppress("ObjectPropertyName")
private var _NumberCircle416: ImageVector? = null
