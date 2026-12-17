package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.ShowChart: ImageVector
    get() {
        if (_ShowChart != null) {
            return _ShowChart!!
        }
        _ShowChart = ImageVector.Builder(
            name = "ShowChart",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(3.5f, 18.49f)
                lineToRelative(6f, -6.01f)
                lineToRelative(4f, 4f)
                lineTo(22f, 6.92f)
                lineToRelative(-1.41f, -1.41f)
                lineToRelative(-7.09f, 7.97f)
                lineToRelative(-4f, -4f)
                lineTo(2f, 16.99f)
                lineToRelative(1.5f, 1.5f)
                close()
            }
        }.build()
        return _ShowChart!!
    }

@Suppress("ObjectPropertyName")
private var _ShowChart: ImageVector? = null
