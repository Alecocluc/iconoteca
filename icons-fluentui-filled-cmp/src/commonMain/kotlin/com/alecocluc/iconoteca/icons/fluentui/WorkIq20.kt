package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.WorkIq20: ImageVector
    get() {
        if (_WorkIq20 != null) {
            return _WorkIq20!!
        }
        _WorkIq20 = ImageVector.Builder(
            name = "WorkIq20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 3f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, 8f)
                arcToRelative(5f, 5f, 0f, false, true, -3f, 4.58f)
                verticalLineTo(12f)
                arcToRelative(3f, 3f, 0f, true, false, -3f, 3f)
                horizontalLineToRelative(0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(12f)
                arcToRelative(2f, 2f, 0f, true, true, 2f, -2f)
                verticalLineToRelative(4f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineTo(16f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, -3f)
                horizontalLineToRelative(-1f)
                arcToRelative(3.98f, 3.98f, 0f, false, true, -2.64f, -1f)
                horizontalLineTo(5.5f)
                arcTo(3.5f, 3.5f, 0f, false, true, 2f, 11.5f)
                verticalLineTo(11f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                close()
            }
        }.build()
        return _WorkIq20!!
    }

@Suppress("ObjectPropertyName")
private var _WorkIq20: ImageVector? = null
