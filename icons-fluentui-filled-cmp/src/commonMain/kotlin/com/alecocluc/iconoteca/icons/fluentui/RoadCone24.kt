package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.RoadCone24: ImageVector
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
                moveTo(11.2f, 2f)
                curveToRelative(-0.58f, 0f, -1.08f, 0.4f, -1.22f, 0.96f)
                arcTo(325.4f, 325.4f, 0f, false, true, 7.59f, 12f)
                horizontalLineToRelative(5.16f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineTo(7.18f)
                lineToRelative(-0.55f, 2f)
                horizontalLineToRelative(7.12f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineTo(6.22f)
                lineToRelative(-0.93f, 3.5f)
                horizontalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(18.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-2.54f)
                lineTo(14.02f, 2.93f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -1.2f, -0.93f)
                horizontalLineToRelative(-1.63f)
                close()
            }
        }.build()
        return _RoadCone24!!
    }

@Suppress("ObjectPropertyName")
private var _RoadCone24: ImageVector? = null
