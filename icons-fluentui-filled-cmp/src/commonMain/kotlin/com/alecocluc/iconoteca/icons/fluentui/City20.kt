package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.City20: ImageVector
    get() {
        if (_City20 != null) {
            return _City20!!
        }
        _City20 = ImageVector.Builder(
            name = "City20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11f, 2f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineTo(4f)
                horizontalLineToRelative(1f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(2.55f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -2f, 2.45f)
                verticalLineTo(18f)
                horizontalLineToRelative(-2f)
                verticalLineTo(8f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                verticalLineToRelative(-0.5f)
                curveTo(8f, 4.67f, 8.67f, 4f, 9.5f, 4f)
                horizontalLineToRelative(1f)
                verticalLineTo(2.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                close()
                moveTo(8.64f, 7.24f)
                curveToRelative(-0.28f, -0.2f, -0.48f, -0.2f, -0.64f, -0.15f)
                arcToRelative(0.77f, 0.77f, 0f, false, false, -0.14f, 0.06f)
                lineTo(4.73f, 9.03f)
                arcTo(1.5f, 1.5f, 0f, false, false, 4f, 10.32f)
                verticalLineToRelative(6.18f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineTo(9f)
                verticalLineTo(8f)
                arcToRelative(1f, 1f, 0f, false, false, -0.36f, -0.76f)
                close()
                moveTo(15.5f, 9f)
                horizontalLineToRelative(-1f)
                curveToRelative(-0.83f, 0f, -1.5f, 0.68f, -1.5f, 1.5f)
                verticalLineTo(18f)
                horizontalLineToRelative(3.5f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineToRelative(-6f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-1f)
                close()
            }
        }.build()
        return _City20!!
    }

@Suppress("ObjectPropertyName")
private var _City20: ImageVector? = null
