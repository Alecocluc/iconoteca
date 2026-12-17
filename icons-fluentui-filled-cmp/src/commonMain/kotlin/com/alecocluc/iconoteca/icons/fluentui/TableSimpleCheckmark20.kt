package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TableSimpleCheckmark20: ImageVector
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
                moveTo(14f, 17f)
                horizontalLineToRelative(-3.5f)
                verticalLineToRelative(-6.5f)
                horizontalLineTo(17f)
                verticalLineTo(14f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, 3f)
                close()
                moveToRelative(3f, -7.5f)
                horizontalLineToRelative(-6.5f)
                verticalLineTo(3f)
                horizontalLineTo(14f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, 3f)
                verticalLineToRelative(3.5f)
                close()
                moveToRelative(-7.5f, 0f)
                verticalLineTo(3f)
                horizontalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, 3f)
                verticalLineToRelative(3.5f)
                horizontalLineToRelative(6.5f)
                close()
                moveToRelative(0f, 7.5f)
                verticalLineToRelative(-6.5f)
                horizontalLineTo(3f)
                verticalLineTo(14f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, 3f)
                horizontalLineToRelative(3.5f)
                close()
                moveToRelative(5.85f, -3.9f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, -0.7f)
                lineToRelative(-1.4f, 1.4f)
                lineToRelative(-0.4f, -0.4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineToRelative(0.75f, 0.75f)
                curveToRelative(0.2f, 0.2f, 0.5f, 0.2f, 0.7f, 0f)
                lineToRelative(1.75f, -1.75f)
                close()
            }
        }.build()
        return _TableSimpleCheckmark20!!
    }

@Suppress("ObjectPropertyName")
private var _TableSimpleCheckmark20: ImageVector? = null
