package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.RoadCone20: ImageVector
    get() {
        if (_RoadCone20 != null) {
            return _RoadCone20!!
        }
        _RoadCone20 = ImageVector.Builder(
            name = "RoadCone20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.38f, 2f)
                arcToRelative(1f, 1f, 0f, false, false, -0.96f, 0.74f)
                lineTo(4.62f, 17f)
                horizontalLineTo(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-2.12f)
                lineToRelative(-3.8f, -14.26f)
                arcToRelative(1f, 1f, 0f, false, false, -0.96f, -0.74f)
                horizontalLineTo(9.38f)
                close()
                moveTo(5.65f, 17f)
                lineToRelative(0.8f, -3f)
                horizontalLineToRelative(5.05f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(6.72f)
                lineToRelative(0.53f, -2f)
                horizontalLineToRelative(3.25f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(7.52f)
                lineToRelative(1.86f, -7f)
                horizontalLineToRelative(1.24f)
                lineToRelative(3.73f, 14f)
                horizontalLineToRelative(-8.7f)
                close()
            }
        }.build()
        return _RoadCone20!!
    }

@Suppress("ObjectPropertyName")
private var _RoadCone20: ImageVector? = null
