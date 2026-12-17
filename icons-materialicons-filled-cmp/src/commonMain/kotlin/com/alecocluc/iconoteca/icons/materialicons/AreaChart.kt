package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.AreaChart: ImageVector
    get() {
        if (_AreaChart != null) {
            return _AreaChart!!
        }
        _AreaChart = ImageVector.Builder(
            name = "AreaChart",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 13f)
                verticalLineToRelative(7f)
                horizontalLineToRelative(18f)
                verticalLineToRelative(-1.5f)
                lineToRelative(-9f, -7f)
                lineTo(8f, 17f)
                lineToRelative(-5f, -4f)
                close()
                moveToRelative(0f, -6f)
                lineToRelative(4f, 3f)
                lineToRelative(5f, -7f)
                lineToRelative(5f, 4f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(8.97f)
                lineToRelative(-9.4f, -7.31f)
                lineToRelative(-3.98f, 5.48f)
                lineTo(3f, 10.44f)
                verticalLineTo(7f)
                close()
            }
        }.build()
        return _AreaChart!!
    }

@Suppress("ObjectPropertyName")
private var _AreaChart: ImageVector? = null
