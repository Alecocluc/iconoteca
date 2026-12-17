package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TableSimpleCheckmark20: ImageVector
    get() {
        if (_TableSimpleCheckmark20 != null) {
            return _TableSimpleCheckmark20!!
        }
        _TableSimpleCheckmark20 = ImageVector.Builder(
            name = "TableSimpleCheckmark20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 3f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, 3f)
                verticalLineToRelative(8f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, 3f)
                horizontalLineToRelative(8f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, -3f)
                verticalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, -3f)
                horizontalLineTo(6f)
                close()
                moveTo(4f, 6f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(3.5f)
                verticalLineToRelative(5.5f)
                horizontalLineTo(4f)
                verticalLineTo(6f)
                close()
                moveToRelative(6.5f, 3.5f)
                verticalLineTo(4f)
                horizontalLineTo(14f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(3.5f)
                horizontalLineToRelative(-5.5f)
                close()
                moveToRelative(-6.5f, 1f)
                horizontalLineToRelative(5.5f)
                verticalLineTo(16f)
                horizontalLineTo(6f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineToRelative(-3.5f)
                close()
                moveToRelative(10.86f, 1.4f)
                curveToRelative(0.2f, 0.2f, 0.2f, 0.5f, 0f, 0.7f)
                lineToRelative(-1.75f, 1.75f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.71f, 0f)
                lineToRelative(-0.75f, -0.75f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, -0.7f)
                lineToRelative(0.4f, 0.4f)
                lineToRelative(1.4f, -1.4f)
                curveToRelative(0.2f, -0.2f, 0.51f, -0.2f, 0.7f, 0f)
                close()
            }
        }.build()
        return _TableSimpleCheckmark20!!
    }

@Suppress("ObjectPropertyName")
private var _TableSimpleCheckmark20: ImageVector? = null
