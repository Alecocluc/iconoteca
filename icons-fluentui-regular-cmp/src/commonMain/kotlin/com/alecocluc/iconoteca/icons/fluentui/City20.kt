package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.City20: ImageVector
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
                moveTo(10f, 2f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineTo(4f)
                horizontalLineToRelative(1f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineTo(9f)
                horizontalLineToRelative(2.5f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(6f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-11f)
                arcTo(1.5f, 1.5f, 0f, false, true, 3f, 16.5f)
                verticalLineToRelative(-6.18f)
                curveToRelative(0f, -0.53f, 0.28f, -1.02f, 0.73f, -1.29f)
                lineToRelative(3f, -1.8f)
                curveToRelative(0.09f, -0.05f, 0.18f, -0.1f, 0.27f, -0.13f)
                verticalLineTo(5.5f)
                curveTo(7f, 4.67f, 7.67f, 4f, 8.5f, 4f)
                horizontalLineToRelative(1f)
                verticalLineTo(2.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                close()
                moveTo(8f, 7.1f)
                curveToRelative(0.56f, 0.2f, 1f, 0.73f, 1f, 1.42f)
                verticalLineTo(17f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-6.5f)
                curveToRelative(0f, -0.65f, 0.42f, -1.2f, 1f, -1.41f)
                verticalLineTo(5.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                horizontalLineToRelative(-3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(1.6f)
                close()
                moveToRelative(4.5f, 2.9f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineTo(17f)
                horizontalLineToRelative(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.5f)
                verticalLineToRelative(-6f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                horizontalLineToRelative(-3f)
                close()
                moveTo(7.24f, 8.09f)
                lineToRelative(-3f, 1.8f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.24f, 0.43f)
                verticalLineToRelative(6.18f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineTo(8f)
                verticalLineTo(8.52f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.76f, -0.43f)
                close()
            }
        }.build()
        return _City20!!
    }

@Suppress("ObjectPropertyName")
private var _City20: ImageVector? = null
