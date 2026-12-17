package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.RoadCone24: ImageVector
    get() {
        if (_RoadCone24 != null) {
            return _RoadCone24!!
        }
        _RoadCone24 = ImageVector.Builder(
            name = "RoadCone24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.18f, 2f)
                curveToRelative(-0.56f, 0f, -1.06f, 0.38f, -1.2f, 0.93f)
                lineTo(5.29f, 20.5f)
                horizontalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(18.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-2.54f)
                lineTo(14.02f, 2.93f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -1.2f, -0.93f)
                horizontalLineToRelative(-1.64f)
                close()
                moveTo(6.84f, 20.5f)
                lineToRelative(0.94f, -3.5f)
                horizontalLineToRelative(5.97f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineTo(8.18f)
                lineToRelative(0.53f, -2f)
                horizontalLineToRelative(4.04f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineTo(9.11f)
                lineToRelative(2.27f, -8.5f)
                horizontalLineToRelative(1.24f)
                lineToRelative(4.54f, 17f)
                horizontalLineTo(6.84f)
                close()
            }
        }.build()
        return _RoadCone24!!
    }

@Suppress("ObjectPropertyName")
private var _RoadCone24: ImageVector? = null
