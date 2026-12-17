package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.System24: ImageVector
    get() {
        if (_System24 != null) {
            return _System24!!
        }
        _System24 = ImageVector.Builder(
            name = "System24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.95f, 5f)
                horizontalLineToRelative(14.1f)
                curveTo(20.68f, 5f, 22f, 6.3f, 22f, 7.92f)
                verticalLineToRelative(8.16f)
                arcTo(2.93f, 2.93f, 0f, false, true, 19.05f, 19f)
                horizontalLineTo(4.95f)
                arcTo(2.93f, 2.93f, 0f, false, true, 2f, 16.08f)
                verticalLineTo(7.92f)
                arcTo(2.93f, 2.93f, 0f, false, true, 4.95f, 5f)
                close()
                moveToRelative(0f, 2f)
                arcToRelative(0.93f, 0.93f, 0f, false, false, -0.95f, 0.92f)
                verticalLineToRelative(8.16f)
                curveToRelative(0f, 0.5f, 0.42f, 0.92f, 0.95f, 0.92f)
                horizontalLineToRelative(14.1f)
                curveToRelative(0.53f, 0f, 0.95f, -0.41f, 0.95f, -0.92f)
                verticalLineTo(7.92f)
                curveToRelative(0f, -0.5f, -0.42f, -0.92f, -0.95f, -0.92f)
                horizontalLineTo(4.95f)
                close()
            }
        }.build()
        return _System24!!
    }

@Suppress("ObjectPropertyName")
private var _System24: ImageVector? = null
