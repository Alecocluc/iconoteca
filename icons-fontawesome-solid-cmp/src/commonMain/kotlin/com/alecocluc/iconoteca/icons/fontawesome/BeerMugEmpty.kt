package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.BeerMugEmpty: ImageVector
    get() {
        if (_BeerMugEmpty != null) {
            return _BeerMugEmpty!!
        }
        _BeerMugEmpty = ImageVector.Builder(
            name = "BeerMugEmpty",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(64f, 80f)
                curveToRelative(0f, -26.5f, 21.5f, -48f, 48f, -48f)
                lineToRelative(288f, 0f)
                curveToRelative(26.5f, 0f, 48f, 21.5f, 48f, 48f)
                lineToRelative(0f, 16f)
                lineToRelative(64f, 0f)
                curveToRelative(35.3f, 0f, 64f, 28.7f, 64f, 64f)
                lineToRelative(0f, 108.2f)
                curveToRelative(0f, 24.2f, -13.7f, 46.4f, -35.4f, 57.2f)
                lineTo(448f, 371.8f)
                lineTo(448f, 384f)
                curveToRelative(0f, 53f, -43f, 96f, -96f, 96f)
                lineToRelative(-192f, 0f)
                curveToRelative(-53f, 0f, -96f, -43f, -96f, -96f)
                lineTo(64f, 80f)
                close()
                moveTo(448f, 300.2f)
                lineToRelative(64f, -32f)
                lineToRelative(0f, -108.2f)
                lineToRelative(-64f, 0f)
                lineToRelative(0f, 140.2f)
                close()
                moveTo(192f, 152f)
                curveToRelative(0f, -13.3f, -10.7f, -24f, -24f, -24f)
                reflectiveCurveToRelative(-24f, 10.7f, -24f, 24f)
                lineToRelative(0f, 208f)
                curveToRelative(0f, 13.3f, 10.7f, 24f, 24f, 24f)
                reflectiveCurveToRelative(24f, -10.7f, 24f, -24f)
                lineToRelative(0f, -208f)
                close()
                moveToRelative(88f, 0f)
                curveToRelative(0f, -13.3f, -10.7f, -24f, -24f, -24f)
                reflectiveCurveToRelative(-24f, 10.7f, -24f, 24f)
                lineToRelative(0f, 208f)
                curveToRelative(0f, 13.3f, 10.7f, 24f, 24f, 24f)
                reflectiveCurveToRelative(24f, -10.7f, 24f, -24f)
                lineToRelative(0f, -208f)
                close()
                moveToRelative(88f, 0f)
                curveToRelative(0f, -13.3f, -10.7f, -24f, -24f, -24f)
                reflectiveCurveToRelative(-24f, 10.7f, -24f, 24f)
                lineToRelative(0f, 208f)
                curveToRelative(0f, 13.3f, 10.7f, 24f, 24f, 24f)
                reflectiveCurveToRelative(24f, -10.7f, 24f, -24f)
                lineToRelative(0f, -208f)
                close()
            }
        }.build()
        return _BeerMugEmpty!!
    }

@Suppress("ObjectPropertyName")
private var _BeerMugEmpty: ImageVector? = null
