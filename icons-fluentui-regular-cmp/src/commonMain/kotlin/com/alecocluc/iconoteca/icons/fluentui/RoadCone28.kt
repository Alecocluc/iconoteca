package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.RoadCone28: ImageVector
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
                curveToRelative(-0.56f, 0f, -1.06f, 0.38f, -1.2f, 0.92f)
                lineTo(5.86f, 24.5f)
                horizontalLineTo(3.08f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(21.84f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0f, -1.5f)
                horizontalLineToRelative(-2.78f)
                lineTo(16.22f, 2.92f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -1.2f, -0.92f)
                horizontalLineToRelative(-2.04f)
                close()
                moveToRelative(-5.5f, 22.25f)
                lineToRelative(1.24f, -4.5f)
                horizontalLineToRelative(7.53f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineTo(9.13f)
                lineToRelative(0.68f, -2.5f)
                horizontalLineToRelative(5.44f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-5.03f)
                lineTo(13.17f, 3.5f)
                horizontalLineToRelative(1.66f)
                lineToRelative(5.69f, 20.75f)
                horizontalLineTo(7.48f)
                close()
            }
        }.build()
        return _RoadCone28!!
    }

@Suppress("ObjectPropertyName")
private var _RoadCone28: ImageVector? = null
