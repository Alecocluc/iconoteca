package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Delete20: ImageVector
    get() {
        if (_Delete20 != null) {
            return _Delete20!!
        }
        _Delete20 = ImageVector.Builder(
            name = "Delete20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.5f, 4f)
                horizontalLineToRelative(3f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -3f, 0f)
                close()
                moveToRelative(-1f, 0f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 5f, 0f)
                horizontalLineToRelative(5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-1.05f)
                lineToRelative(-1.2f, 10.34f)
                arcTo(3f, 3f, 0f, false, true, 12.27f, 18f)
                horizontalLineTo(7.73f)
                arcToRelative(3f, 3f, 0f, false, true, -2.98f, -2.66f)
                lineTo(3.55f, 5f)
                horizontalLineTo(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(5f)
                close()
                moveTo(5.74f, 15.23f)
                arcTo(2f, 2f, 0f, false, false, 7.73f, 17f)
                horizontalLineToRelative(4.54f)
                arcToRelative(2f, 2f, 0f, false, false, 1.99f, -1.77f)
                lineTo(15.44f, 5f)
                horizontalLineTo(4.56f)
                lineToRelative(1.18f, 10.23f)
                close()
                moveTo(8.5f, 7.5f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(6f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineTo(8f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                close()
                moveTo(12f, 8f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineToRelative(6f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(8f)
                close()
            }
        }.build()
        return _Delete20!!
    }

@Suppress("ObjectPropertyName")
private var _Delete20: ImageVector? = null
