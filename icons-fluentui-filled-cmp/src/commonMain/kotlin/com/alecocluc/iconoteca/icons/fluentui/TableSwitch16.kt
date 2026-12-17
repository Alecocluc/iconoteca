package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TableSwitch16: ImageVector
    get() {
        if (_TableSwitch16 != null) {
            return _TableSwitch16!!
        }
        _TableSwitch16 = ImageVector.Builder(
            name = "TableSwitch16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.85f, 0.15f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.7f)
                lineTo(7.29f, 2f)
                horizontalLineTo(5f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, 3f)
                verticalLineToRelative(2.3f)
                lineTo(0.85f, 6.14f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.7f)
                lineToRelative(2f, 2f)
                curveToRelative(0.2f, 0.2f, 0.5f, 0.2f, 0.7f, 0f)
                lineToRelative(2f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, -0.7f)
                lineTo(3f, 7.29f)
                verticalLineTo(5f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(2.3f)
                lineTo(6.14f, 4.15f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.7f, 0.7f)
                lineToRelative(2f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.7f)
                lineToRelative(-2f, -2f)
                close()
                moveTo(5f, 10f)
                horizontalLineTo(2.5f)
                curveToRelative(0.38f, 0f, 0.77f, -0.15f, 1.06f, -0.44f)
                lineTo(5f, 8.12f)
                verticalLineTo(10f)
                close()
                moveToRelative(1f, 0f)
                verticalLineTo(6f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(4f)
                horizontalLineTo(6f)
                close()
                moveToRelative(4f, -5f)
                horizontalLineTo(8.12f)
                lineToRelative(1.44f, -1.44f)
                curveToRelative(0.3f, -0.3f, 0.44f, -0.68f, 0.44f, -1.06f)
                verticalLineTo(5f)
                close()
                moveToRelative(-5f, 6f)
                horizontalLineTo(2f)
                verticalLineToRelative(0.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 4.5f, 14f)
                horizontalLineTo(5f)
                verticalLineToRelative(-3f)
                close()
                moveToRelative(1f, 3f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(-3f)
                horizontalLineTo(6f)
                verticalLineToRelative(3f)
                close()
                moveToRelative(5f, 0f)
                verticalLineToRelative(-3f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(0.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineTo(11f)
                close()
                moveToRelative(3f, -8f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(-3f)
                verticalLineTo(6f)
                horizontalLineToRelative(3f)
                close()
                moveToRelative(0f, -1f)
                verticalLineToRelative(-0.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 11.5f, 2f)
                horizontalLineTo(11f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(3f)
                close()
            }
        }.build()
        return _TableSwitch16!!
    }

@Suppress("ObjectPropertyName")
private var _TableSwitch16: ImageVector? = null
