package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CircleImage20: ImageVector
    get() {
        if (_CircleImage20 != null) {
            return _CircleImage20!!
        }
        _CircleImage20 = ImageVector.Builder(
            name = "CircleImage20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15.5f, 8f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 2.5f, 2.5f)
                verticalLineToRelative(5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineToRelative(-5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 8f, 15.5f)
                verticalLineToRelative(-5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 10.5f, 8f)
                horizontalLineToRelative(5f)
                close()
                moveToRelative(-1.8f, 6.41f)
                arcToRelative(1f, 1f, 0f, false, false, -1.4f, 0f)
                lineToRelative(-2.45f, 2.44f)
                curveToRelative(0.2f, 0.1f, 0.42f, 0.15f, 0.65f, 0.15f)
                horizontalLineToRelative(5f)
                curveToRelative(0.23f, 0f, 0.45f, -0.05f, 0.65f, -0.15f)
                lineToRelative(-2.44f, -2.44f)
                close()
                moveTo(10.5f, 9f)
                curveTo(9.67f, 9f, 9f, 9.67f, 9f, 10.5f)
                verticalLineToRelative(5f)
                curveToRelative(0f, 0.23f, 0.05f, 0.45f, 0.15f, 0.65f)
                lineToRelative(2.44f, -2.44f)
                arcToRelative(2f, 2f, 0f, false, true, 2.82f, 0f)
                lineToRelative(2.44f, 2.44f)
                curveToRelative(0.1f, -0.2f, 0.15f, -0.42f, 0.15f, -0.65f)
                verticalLineToRelative(-5f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-5f)
                close()
                moveTo(8f, 2f)
                arcToRelative(6f, 6f, 0f, false, true, 5.91f, 5f)
                horizontalLineTo(12.9f)
                arcTo(5f, 5f, 0f, true, false, 7f, 12.9f)
                verticalLineToRelative(1.01f)
                arcTo(6f, 6f, 0f, false, true, 8f, 2f)
                close()
                moveToRelative(7f, 8f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -2f)
                close()
            }
        }.build()
        return _CircleImage20!!
    }

@Suppress("ObjectPropertyName")
private var _CircleImage20: ImageVector? = null
