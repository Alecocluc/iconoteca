package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Delete16: ImageVector
    get() {
        if (_Delete16 != null) {
            return _Delete16!!
        }
        _Delete16 = ImageVector.Builder(
            name = "Delete16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7f, 3f)
                horizontalLineToRelative(2f)
                arcToRelative(1f, 1f, 0f, false, false, -2f, 0f)
                close()
                moveTo(6f, 3f)
                arcToRelative(2f, 2f, 0f, true, true, 4f, 0f)
                horizontalLineToRelative(4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-0.56f)
                lineToRelative(-1.2f, 8.84f)
                arcTo(2.5f, 2.5f, 0f, false, true, 9.74f, 15f)
                horizontalLineToRelative(-3.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.48f, -2.16f)
                lineTo(2.57f, 4f)
                horizontalLineTo(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(4f)
                close()
                moveToRelative(1f, 3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineToRelative(5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineToRelative(-5f)
                close()
                moveTo(9.5f, 6f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineToRelative(-5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                close()
                moveToRelative(-4.74f, 6.7f)
                curveToRelative(0.1f, 0.75f, 0.74f, 1.3f, 1.49f, 1.3f)
                horizontalLineToRelative(3.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 1.5f, -1.3f)
                lineTo(12.42f, 4f)
                horizontalLineTo(3.57f)
                lineToRelative(1.19f, 8.7f)
                close()
            }
        }.build()
        return _Delete16!!
    }

@Suppress("ObjectPropertyName")
private var _Delete16: ImageVector? = null
