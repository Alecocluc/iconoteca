package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.RoadCone48: ImageVector
    get() {
        if (_RoadCone48 != null) {
            return _RoadCone48!!
        }
        _RoadCone48 = ImageVector.Builder(
            name = "RoadCone48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(22.39f, 4f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -2.43f, 1.91f)
                arcTo(650.69f, 650.69f, 0f, false, true, 15.19f, 24f)
                horizontalLineTo(25.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 0f, 3f)
                horizontalLineTo(14.36f)
                lineToRelative(-1.1f, 4f)
                horizontalLineTo(27.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, 3f)
                horizontalLineTo(12.44f)
                curveToRelative(-0.65f, 2.4f, -1.27f, 4.74f, -1.86f, 7f)
                horizontalLineTo(5.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, 3f)
                horizontalLineToRelative(37f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 0f, -3f)
                horizontalLineToRelative(-5.08f)
                lineTo(28.05f, 5.86f)
                arcTo(2.5f, 2.5f, 0f, false, false, 25.63f, 4f)
                horizontalLineTo(22.4f)
                close()
            }
        }.build()
        return _RoadCone48!!
    }

@Suppress("ObjectPropertyName")
private var _RoadCone48: ImageVector? = null
