package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.RoadCone28: ImageVector
    get() {
        if (_RoadCone28 != null) {
            return _RoadCone28!!
        }
        _RoadCone28 = ImageVector.Builder(
            name = "RoadCone28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.98f, 2f)
                curveToRelative(-0.56f, 0f, -1.05f, 0.38f, -1.2f, 0.92f)
                lineTo(8.67f, 14.25f)
                horizontalLineToRelative(6.58f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-7f)
                lineToRelative(-0.68f, 2.5f)
                horizontalLineToRelative(8.68f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineTo(7.16f)
                lineToRelative(-1.3f, 4.75f)
                horizontalLineTo(3.08f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(21.84f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0f, -1.5f)
                horizontalLineToRelative(-2.78f)
                lineTo(16.22f, 2.92f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -1.2f, -0.92f)
                horizontalLineToRelative(-2.04f)
                close()
            }
        }.build()
        return _RoadCone28!!
    }

@Suppress("ObjectPropertyName")
private var _RoadCone28: ImageVector? = null
