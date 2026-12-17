package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.LinkAdd20: ImageVector
    get() {
        if (_LinkAdd20 != null) {
            return _LinkAdd20!!
        }
        _LinkAdd20 = ImageVector.Builder(
            name = "LinkAdd20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18f, 8f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, -4f)
                horizontalLineToRelative(-2.1f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.1f, 1.5f)
                horizontalLineToRelative(2.16f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 2f, 3.76f)
                curveToRelative(0.49f, 0.15f, 0.94f, 0.37f, 1.36f, 0.64f)
                curveToRelative(0.3f, -0.56f, 0.48f, -1.21f, 0.48f, -1.9f)
                close()
                moveTo(8.75f, 4.75f)
                arcTo(0.75f, 0.75f, 0f, false, false, 8f, 4f)
                horizontalLineTo(5.8f)
                arcToRelative(4f, 4f, 0f, false, false, 0.2f, 8f)
                horizontalLineToRelative(2.1f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.1f, -1.5f)
                horizontalLineTo(5.84f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 0.16f, -5f)
                horizontalLineToRelative(2.1f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.65f, -0.75f)
                close()
                moveToRelative(5f, 2.5f)
                horizontalLineToRelative(-7.6f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.1f, 1.5f)
                horizontalLineToRelative(7.6f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.1f, -1.5f)
                close()
                moveTo(19f, 14.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 9f, 0f)
                close()
                moveToRelative(-4f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineTo(14f)
                horizontalLineToRelative(-1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineTo(14f)
                verticalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(15f)
                horizontalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(15f)
                verticalLineToRelative(-1.5f)
                close()
            }
        }.build()
        return _LinkAdd20!!
    }

@Suppress("ObjectPropertyName")
private var _LinkAdd20: ImageVector? = null
