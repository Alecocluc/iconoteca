package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.AreaChart: ImageVector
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
                fillAlpha = 0.3f,
            ) {
                moveToRelative(19f, 16.95f)
                lineToRelative(-7f, -5.45f)
                lineTo(8f, 17f)
                lineToRelative(-3f, -2.4f)
                verticalLineTo(11f)
                lineToRelative(2.44f, 1.83f)
                lineToRelative(4.96f, -6.95f)
                lineTo(16.3f, 9f)
                horizontalLineTo(19f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(17f, 7f)
                lineToRelative(-5f, -4f)
                lineToRelative(-5f, 7f)
                lineToRelative(-4f, -3f)
                verticalLineToRelative(13f)
                horizontalLineToRelative(18f)
                verticalLineTo(7f)
                horizontalLineToRelative(-4f)
                close()
                moveToRelative(2f, 9.95f)
                lineToRelative(-7f, -5.45f)
                lineTo(8f, 17f)
                lineToRelative(-3f, -2.4f)
                verticalLineTo(11f)
                lineToRelative(2.44f, 1.83f)
                lineToRelative(4.96f, -6.95f)
                lineTo(16.3f, 9f)
                horizontalLineTo(19f)
                verticalLineToRelative(7.95f)
                close()
            }
        }.build()
        return _AreaChart!!
    }

@Suppress("ObjectPropertyName")
private var _AreaChart: ImageVector? = null
