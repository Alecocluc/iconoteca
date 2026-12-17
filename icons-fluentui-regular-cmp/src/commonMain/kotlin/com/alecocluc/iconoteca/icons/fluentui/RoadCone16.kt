package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.RoadCone16: ImageVector
    get() {
        if (_RoadCone16 != null) {
            return _RoadCone16!!
        }
        _RoadCone16 = ImageVector.Builder(
            name = "RoadCone16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.46f, 1f)
                arcToRelative(1f, 1f, 0f, false, false, -0.97f, 0.76f)
                lineTo(3.43f, 14f)
                horizontalLineTo(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(13f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-1.93f)
                lineTo(9.5f, 1.76f)
                arcTo(1f, 1f, 0f, false, false, 8.54f, 1f)
                horizontalLineTo(7.46f)
                close()
                moveToRelative(4.08f, 13f)
                horizontalLineTo(4.46f)
                lineToRelative(0.63f, -2.5f)
                horizontalLineToRelative(4.16f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(5.34f)
                lineToRelative(0.5f, -2f)
                horizontalLineTo(8.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(6.09f)
                lineTo(7.46f, 2f)
                horizontalLineToRelative(1.08f)
                lineToRelative(3f, 12f)
                close()
            }
        }.build()
        return _RoadCone16!!
    }

@Suppress("ObjectPropertyName")
private var _RoadCone16: ImageVector? = null
