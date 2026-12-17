package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CircleImage20: ImageVector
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
                moveTo(12.3f, 14.41f)
                arcToRelative(1f, 1f, 0f, false, true, 1.4f, 0f)
                lineToRelative(3.18f, 3.18f)
                curveToRelative(-0.4f, 0.26f, -0.87f, 0.41f, -1.38f, 0.41f)
                horizontalLineToRelative(-5f)
                curveToRelative(-0.51f, 0f, -0.98f, -0.15f, -1.38f, -0.41f)
                lineToRelative(3.17f, -3.18f)
                close()
                moveTo(15.5f, 8f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 2.5f, 2.5f)
                verticalLineToRelative(5f)
                curveToRelative(0f, 0.5f, -0.15f, 0.98f, -0.41f, 1.38f)
                lineTo(14.4f, 13.7f)
                arcToRelative(2f, 2f, 0f, false, false, -2.82f, 0f)
                lineTo(8.4f, 16.88f)
                curveTo(8.15f, 16.48f, 8f, 16f, 8f, 15.5f)
                verticalLineToRelative(-5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 10.5f, 8f)
                horizontalLineToRelative(5f)
                close()
                moveTo(8f, 2f)
                arcToRelative(6f, 6f, 0f, false, true, 5.91f, 5f)
                horizontalLineTo(10.5f)
                arcTo(3.5f, 3.5f, 0f, false, false, 7f, 10.5f)
                verticalLineToRelative(3.41f)
                arcTo(6f, 6f, 0f, false, true, 8f, 2f)
                close()
                moveToRelative(7f, 8f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -2f)
                close()
            }
        }.build()
        return _CircleImage20!!
    }

@Suppress("ObjectPropertyName")
private var _CircleImage20: ImageVector? = null
