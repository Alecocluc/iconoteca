package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.SsidChart: ImageVector
    get() {
        if (_SsidChart != null) {
            return _SsidChart!!
        }
        _SsidChart = ImageVector.Builder(
            name = "SsidChart",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21f, 5.47f)
                lineTo(12f, 12f)
                lineTo(7.62f, 7.62f)
                lineTo(3f, 11f)
                verticalLineTo(8.52f)
                lineTo(7.83f, 5f)
                lineToRelative(4.38f, 4.38f)
                lineTo(21f, 3f)
                verticalLineToRelative(2.47f)
                close()
                moveTo(21f, 15f)
                horizontalLineToRelative(-4.7f)
                lineToRelative(-4.17f, 3.34f)
                lineTo(6f, 12.41f)
                lineToRelative(-3f, 2.13f)
                verticalLineTo(17f)
                lineToRelative(2.8f, -2f)
                lineToRelative(6.2f, 6f)
                lineToRelative(5f, -4f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(-2f)
                close()
            }
        }.build()
        return _SsidChart!!
    }

@Suppress("ObjectPropertyName")
private var _SsidChart: ImageVector? = null
