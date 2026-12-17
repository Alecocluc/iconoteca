package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.RoadCone32: ImageVector
    get() {
        if (_RoadCone32 != null) {
            return _RoadCone32!!
        }
        _RoadCone32 = ImageVector.Builder(
            name = "RoadCone32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.77f, 2f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -1.43f, 1.06f)
                lineTo(5.76f, 28f)
                horizontalLineTo(3f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(26f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineToRelative(-2.76f)
                lineTo(18.66f, 3.06f)
                arcTo(1.5f, 1.5f, 0f, false, false, 17.23f, 2f)
                horizontalLineToRelative(-2.46f)
                close()
                moveTo(7.85f, 28f)
                lineToRelative(1.66f, -5.46f)
                arcToRelative(1f, 1f, 0f, false, false, 0.49f, 0.13f)
                horizontalLineToRelative(8.5f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineToRelative(-8.42f)
                lineToRelative(0.8f, -2.67f)
                horizontalLineTo(17f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineToRelative(-5.5f)
                lineToRelative(3.64f, -12f)
                horizontalLineToRelative(1.72f)
                lineToRelative(7.3f, 24f)
                horizontalLineTo(7.84f)
                close()
            }
        }.build()
        return _RoadCone32!!
    }

@Suppress("ObjectPropertyName")
private var _RoadCone32: ImageVector? = null
