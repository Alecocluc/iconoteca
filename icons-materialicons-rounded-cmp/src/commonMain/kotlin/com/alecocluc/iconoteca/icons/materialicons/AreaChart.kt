package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.AreaChart: ImageVector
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
                moveToRelative(8f, 17f)
                lineToRelative(3.39f, -4.66f)
                curveToRelative(0.33f, -0.46f, 0.98f, -0.55f, 1.42f, -0.2f)
                lineTo(21f, 18.5f)
                verticalLineToRelative(0.5f)
                curveToRelative(0f, 0.55f, -0.45f, 1f, -1f, 1f)
                horizontalLineTo(4f)
                curveToRelative(-0.55f, 0f, -1f, -0.45f, -1f, -1f)
                verticalLineToRelative(-5.72f)
                curveToRelative(0.22f, 0f, 0.44f, 0.07f, 0.62f, 0.22f)
                lineTo(8f, 17f)
                close()
                moveToRelative(-5f, -6f)
                curveToRelative(0.44f, 0f, 0.88f, 0.15f, 1.25f, 0.44f)
                lineToRelative(3.37f, 2.69f)
                lineToRelative(2.77f, -3.81f)
                curveToRelative(0.66f, -0.91f, 1.95f, -1.1f, 2.85f, -0.4f)
                lineTo(21f, 15.97f)
                verticalLineTo(8f)
                curveToRelative(0f, -0.55f, -0.45f, -1f, -1f, -1f)
                horizontalLineToRelative(-3f)
                lineToRelative(-4.18f, -3.34f)
                arcToRelative(0.998f, 0.998f, 0f, false, false, -1.44f, 0.2f)
                lineTo(7f, 10f)
                lineTo(3.6f, 7.45f)
                curveToRelative(-0.18f, -0.13f, -0.39f, -0.2f, -0.6f, -0.2f)
                verticalLineTo(11f)
                close()
            }
        }.build()
        return _AreaChart!!
    }

@Suppress("ObjectPropertyName")
private var _AreaChart: ImageVector? = null
