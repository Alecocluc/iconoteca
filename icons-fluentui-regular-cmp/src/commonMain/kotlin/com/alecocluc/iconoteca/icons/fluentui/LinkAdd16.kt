package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.LinkAdd16: ImageVector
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
                moveTo(9.5f, 3f)
                horizontalLineToRelative(1f)
                arcTo(3.5f, 3.5f, 0f, false, true, 14f, 6.6f)
                curveToRelative(-0.32f, -0.17f, -0.66f, -0.3f, -1.02f, -0.4f)
                arcTo(2.5f, 2.5f, 0f, false, false, 10.66f, 4f)
                horizontalLineTo(9.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.09f, -1f)
                horizontalLineToRelative(0.09f)
                close()
                moveToRelative(-3.3f, 7f)
                curveToRelative(0.1f, -0.35f, 0.24f, -0.68f, 0.4f, -1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.1f, 0f)
                horizontalLineTo(5.34f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 0.16f, -5f)
                horizontalLineToRelative(1.09f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.09f, -1f)
                horizontalLineTo(5.3f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 0.2f, 7f)
                horizontalLineToRelative(0.7f)
                close()
                moveToRelative(2.14f, -3f)
                curveToRelative(0.69f, -0.49f, 1.5f, -0.82f, 2.38f, -0.95f)
                arcTo(0.5f, 0.5f, 0f, false, false, 10.5f, 6f)
                horizontalLineTo(5.41f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.09f, 1f)
                horizontalLineToRelative(2.84f)
                close()
                moveTo(16f, 11.5f)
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
