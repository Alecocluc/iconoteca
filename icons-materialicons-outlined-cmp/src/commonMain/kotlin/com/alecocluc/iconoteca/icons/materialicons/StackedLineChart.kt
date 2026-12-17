package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.StackedLineChart: ImageVector
    get() {
        if (_StackedLineChart != null) {
            return _StackedLineChart!!
        }
        _StackedLineChart = ImageVector.Builder(
            name = "StackedLineChart",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(2f, 19.99f)
                lineToRelative(7.5f, -7.51f)
                lineToRelative(4f, 4f)
                lineToRelative(7.09f, -7.97f)
                lineTo(22f, 9.92f)
                lineToRelative(-8.5f, 9.56f)
                lineToRelative(-4f, -4f)
                lineToRelative(-6f, 6.01f)
                lineToRelative(-1.5f, -1.5f)
                close()
                moveToRelative(1.5f, -4.5f)
                lineToRelative(6f, -6.01f)
                lineToRelative(4f, 4f)
                lineTo(22f, 3.92f)
                lineToRelative(-1.41f, -1.41f)
                lineToRelative(-7.09f, 7.97f)
                lineToRelative(-4f, -4f)
                lineTo(2f, 13.99f)
                lineToRelative(1.5f, 1.5f)
                close()
            }
        }.build()
        return _StackedLineChart!!
    }

@Suppress("ObjectPropertyName")
private var _StackedLineChart: ImageVector? = null
