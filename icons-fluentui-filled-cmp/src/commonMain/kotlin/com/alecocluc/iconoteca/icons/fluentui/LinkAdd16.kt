package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.LinkAdd16: ImageVector
    get() {
        if (_LinkAdd16 != null) {
            return _LinkAdd16!!
        }
        _LinkAdd16 = ImageVector.Builder(
            name = "LinkAdd16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.75f, 3f)
                horizontalLineToRelative(0.52f)
                curveToRelative(2f, 0f, 3.65f, 1.6f, 3.73f, 3.6f)
                arcToRelative(5.46f, 5.46f, 0f, false, false, -1.6f, -0.53f)
                arcToRelative(2.24f, 2.24f, 0f, false, false, -1.98f, -1.56f)
                lineToRelative(-0.15f, -0.01f)
                horizontalLineToRelative(-0.52f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.1f, -1.5f)
                horizontalLineToRelative(0.1f)
                close()
                moveToRelative(-3.66f, 7.5f)
                curveToRelative(0.1f, -0.5f, 0.25f, -0.98f, 0.47f, -1.43f)
                arcTo(0.75f, 0.75f, 0f, false, false, 6.25f, 9f)
                horizontalLineTo(5.6f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, 0.15f, -4.5f)
                horizontalLineToRelative(0.6f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.1f, -1.5f)
                horizontalLineToRelative(-0.7f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, 0.2f, 7.5f)
                horizontalLineToRelative(0.34f)
                close()
                moveToRelative(1.64f, -3f)
                arcToRelative(5.48f, 5.48f, 0f, false, true, 2.85f, -1.42f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.33f, -0.08f)
                horizontalLineToRelative(-4.6f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.1f, 1.5f)
                horizontalLineToRelative(1.98f)
                close()
                moveToRelative(8.27f, 4f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 9f, 0f)
                close()
                moveToRelative(-4f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineTo(11f)
                horizontalLineTo(9.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineTo(11f)
                verticalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(12f)
                horizontalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(12f)
                verticalLineTo(9.5f)
                close()
            }
        }.build()
        return _LinkAdd16!!
    }

@Suppress("ObjectPropertyName")
private var _LinkAdd16: ImageVector? = null
