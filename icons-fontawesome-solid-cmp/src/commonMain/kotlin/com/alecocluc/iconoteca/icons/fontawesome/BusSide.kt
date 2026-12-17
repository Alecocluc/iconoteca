package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.BusSide: ImageVector
    get() {
        if (_BusSide != null) {
            return _BusSide!!
        }
        _BusSide = ImageVector.Builder(
            name = "BusSide",
            defaultWidth = 640.dp,
            defaultHeight = 512.dp,
            viewportWidth = 640f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 0f)
                curveToRelative(88.4f, 0f, 160f, 71.6f, 160f, 160f)
                lineToRelative(0f, 224f)
                curveToRelative(0f, 35.3f, -28.7f, 64f, -64f, 64f)
                lineToRelative(-5.6f, 0f)
                curveToRelative(-13.2f, 37.3f, -48.6f, 64f, -90.4f, 64f)
                reflectiveCurveToRelative(-77.3f, -26.7f, -90.4f, -64f)
                lineToRelative(-139.1f, 0f)
                curveToRelative(-13.2f, 37.3f, -48.7f, 64f, -90.4f, 64f)
                reflectiveCurveToRelative(-77.2f, -26.7f, -90.4f, -64f)
                lineTo(64f, 448f)
                curveToRelative(-35.3f, 0f, -64f, -28.7f, -64f, -64f)
                lineTo(0f, 96f)
                curveTo(0f, 43f, 43f, 0f, 96f, 0f)
                lineTo(480f, 0f)
                close()
                moveTo(160f, 368f)
                arcToRelative(48f, 48f, 0f, true, false, 0f, 96f)
                arcToRelative(48f, 48f, 0f, true, false, 0f, -96f)
                close()
                moveToRelative(320f, 0f)
                arcToRelative(48f, 48f, 0f, true, false, 0f, 96f)
                arcToRelative(48f, 48f, 0f, true, false, 0f, -96f)
                close()
                moveToRelative(0f, -304f)
                curveToRelative(-17.7f, 0f, -32f, 14.3f, -32f, 32f)
                lineToRelative(0f, 192f)
                curveToRelative(0f, 17.7f, 14.3f, 32f, 32f, 32f)
                lineToRelative(64f, 0f)
                curveToRelative(17.7f, 0f, 32f, -14.3f, 32f, -32f)
                lineToRelative(0f, -128f)
                curveToRelative(0f, -53f, -43f, -96f, -96f, -96f)
                close()
                moveTo(248f, 224f)
                lineToRelative(104f, 0f)
                curveToRelative(17.7f, 0f, 32f, -14.3f, 32f, -32f)
                lineToRelative(0f, -96f)
                curveToRelative(0f, -17.7f, -14.3f, -32f, -32f, -32f)
                lineToRelative(-104f, 0f)
                lineToRelative(0f, 160f)
                close()
                moveTo(96f, 64f)
                curveTo(78.3f, 64f, 64f, 78.3f, 64f, 96f)
                lineToRelative(0f, 96f)
                curveToRelative(0f, 17.7f, 14.3f, 32f, 32f, 32f)
                lineToRelative(104f, 0f)
                lineToRelative(0f, -160f)
                lineToRelative(-104f, 0f)
                close()
            }
        }.build()
        return _BusSide!!
    }

@Suppress("ObjectPropertyName")
private var _BusSide: ImageVector? = null
