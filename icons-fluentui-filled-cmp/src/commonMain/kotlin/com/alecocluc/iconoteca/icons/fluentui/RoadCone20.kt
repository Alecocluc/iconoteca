package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.RoadCone20: ImageVector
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
                moveTo(8.42f, 2.76f)
                arcTo(1f, 1f, 0f, false, true, 9.4f, 2f)
                horizontalLineToRelative(1.23f)
                arcToRelative(1f, 1f, 0f, false, true, 0.96f, 0.74f)
                lineTo(15.38f, 17f)
                horizontalLineToRelative(2.12f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(2.11f)
                lineToRelative(0.8f, -3f)
                horizontalLineToRelative(6.09f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(5.69f)
                lineToRelative(0.45f, -1.63f)
                lineToRelative(0.1f, -0.37f)
                horizontalLineToRelative(4.26f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(6.52f)
                curveToRelative(0.68f, -2.48f, 1.35f, -4.96f, 1.9f, -7.24f)
                close()
            }
        }.build()
        return _RoadCone20!!
    }

@Suppress("ObjectPropertyName")
private var _RoadCone20: ImageVector? = null
