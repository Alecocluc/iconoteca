package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.KiwiBird: ImageVector
    get() {
        if (_KiwiBird != null) {
            return _KiwiBird!!
        }
        _KiwiBird = ImageVector.Builder(
            name = "KiwiBird",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(291.2f, 388.4f)
                curveToRelative(31.2f, -18.8f, 64.7f, -36.4f, 101.1f, -36.4f)
                lineToRelative(55.7f, 0f)
                curveToRelative(4.6f, 0f, 9.1f, -0.2f, 13.6f, -0.7f)
                lineToRelative(85.3f, 121.9f)
                curveToRelative(4f, 5.7f, 11.3f, 8.2f, 17.9f, 6.1f)
                reflectiveCurveTo(576f, 471f, 576f, 464f)
                lineToRelative(0f, -240f)
                curveToRelative(0f, -70.7f, -57.3f, -128f, -128f, -128f)
                lineToRelative(-55.7f, 0f)
                curveTo(355.9f, 96f, 322.4f, 78.4f, 291.2f, 59.6f)
                curveTo(262.3f, 42.1f, 228.3f, 32f, 192f, 32f)
                curveTo(86f, 32f, 0f, 118f, 0f, 224f)
                curveTo(0f, 295.1f, 38.6f, 357.1f, 96f, 390.3f)
                lineTo(96f, 456f)
                curveToRelative(0f, 13.3f, 10.7f, 24f, 24f, 24f)
                reflectiveCurveToRelative(24f, -10.7f, 24f, -24f)
                lineToRelative(0f, -46f)
                curveToRelative(15.3f, 3.9f, 31.4f, 6f, 48f, 6f)
                curveToRelative(5.4f, 0f, 10.7f, -0.2f, 16f, -0.7f)
                lineToRelative(0f, 40.7f)
                curveToRelative(0f, 13.3f, 10.7f, 24f, 24f, 24f)
                reflectiveCurveToRelative(24f, -10.7f, 24f, -24f)
                lineToRelative(0f, -50.9f)
                curveToRelative(12.4f, -4.4f, 24.2f, -10f, 35.2f, -16.7f)
                close()
                moveTo(448f, 200f)
                arcToRelative(24f, 24f, 0f, true, true, 0f, 48f)
                arcToRelative(24f, 24f, 0f, true, true, 0f, -48f)
                close()
            }
        }.build()
        return _KiwiBird!!
    }

@Suppress("ObjectPropertyName")
private var _KiwiBird: ImageVector? = null
