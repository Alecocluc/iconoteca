package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.RoadCone48: ImageVector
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
                moveTo(22.37f, 4f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -2.42f, 1.86f)
                lineTo(10.58f, 41f)
                horizontalLineTo(5.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, 3f)
                horizontalLineToRelative(37f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 0f, -3f)
                horizontalLineToRelative(-5.08f)
                lineTo(28.05f, 5.86f)
                arcTo(2.5f, 2.5f, 0f, false, false, 25.63f, 4f)
                horizontalLineToRelative(-3.26f)
                close()
                moveToRelative(-8.68f, 37f)
                lineToRelative(1.86f, -7f)
                horizontalLineTo(27.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, -3f)
                horizontalLineTo(16.35f)
                lineToRelative(1.07f, -4f)
                horizontalLineToRelative(8.08f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, -3f)
                horizontalLineToRelative(-7.28f)
                lineToRelative(4.53f, -17f)
                horizontalLineToRelative(2.5f)
                lineToRelative(9.06f, 34f)
                horizontalLineTo(13.7f)
                close()
            }
        }.build()
        return _RoadCone48!!
    }

@Suppress("ObjectPropertyName")
private var _RoadCone48: ImageVector? = null
