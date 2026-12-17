package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CircleImage16: ImageVector
    get() {
        if (_CircleImage16 != null) {
            return _CircleImage16!!
        }
        _CircleImage16 = ImageVector.Builder(
            name = "CircleImage16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.47f, 11.24f)
                curveToRelative(0.3f, -0.3f, 0.77f, -0.3f, 1.06f, 0f)
                lineToRelative(2.49f, 2.48f)
                curveToRelative(-0.3f, 0.18f, -0.65f, 0.28f, -1.02f, 0.28f)
                horizontalLineTo(8f)
                curveToRelative(-0.37f, 0f, -0.72f, -0.1f, -1.02f, -0.28f)
                lineToRelative(2.49f, -2.48f)
                close()
                moveTo(12f, 6f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(4f)
                curveToRelative(0f, 0.37f, -0.1f, 0.72f, -0.28f, 1.02f)
                lineToRelative(-2.48f, -2.49f)
                arcToRelative(1.75f, 1.75f, 0f, false, false, -2.48f, 0f)
                lineToRelative(-2.48f, 2.49f)
                curveTo(6.1f, 12.72f, 6f, 12.37f, 6f, 12f)
                verticalLineTo(8f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(4f)
                close()
                moveTo(6.5f, 1f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 4.47f, 4f)
                horizontalLineTo(7.75f)
                arcTo(2.75f, 2.75f, 0f, false, false, 5f, 7.75f)
                verticalLineToRelative(2f)
                arcTo(4.5f, 4.5f, 0f, false, true, 6.5f, 1f)
                close()
                moveToRelative(5f, 6.75f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0f, 1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                close()
            }
        }.build()
        return _CircleImage16!!
    }

@Suppress("ObjectPropertyName")
private var _CircleImage16: ImageVector? = null
