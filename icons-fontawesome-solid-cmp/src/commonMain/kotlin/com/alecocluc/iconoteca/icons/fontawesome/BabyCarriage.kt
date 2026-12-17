package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.BabyCarriage: ImageVector
    get() {
        if (_BabyCarriage != null) {
            return _BabyCarriage!!
        }
        _BabyCarriage = ImageVector.Builder(
            name = "BabyCarriage",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(64f, 208f)
                lineToRelative(0f, 80f)
                curveToRelative(0f, 53f, 43f, 96f, 96f, 96f)
                lineToRelative(192f, 0f)
                curveToRelative(53f, 0f, 96f, -43f, 96f, -96f)
                lineToRelative(0f, -112f)
                lineToRelative(40f, 0f)
                curveToRelative(13.3f, 0f, 24f, -10.7f, 24f, -24f)
                reflectiveCurveToRelative(-10.7f, -24f, -24f, -24f)
                lineToRelative(-64f, 0f)
                curveToRelative(-13.3f, 0f, -24f, 10.7f, -24f, 24f)
                lineToRelative(0f, 56f)
                lineToRelative(-336f, 0f)
                close()
                moveToRelative(0.2f, -48f)
                lineToRelative(223.8f, 0f)
                lineToRelative(0f, -128f)
                curveToRelative(0f, -17.7f, -14.3f, -32f, -32f, -32f)
                lineTo(232f, 0f)
                curveTo(141.9f, 0f, 68.4f, 70.9f, 64.2f, 160f)
                close()
                moveTo(160f, 464f)
                arcToRelative(48f, 48f, 0f, true, false, -96f, 0f)
                arcToRelative(48f, 48f, 0f, true, false, 96f, 0f)
                close()
                moveToRelative(288f, 0f)
                arcToRelative(48f, 48f, 0f, true, false, -96f, 0f)
                arcToRelative(48f, 48f, 0f, true, false, 96f, 0f)
                close()
            }
        }.build()
        return _BabyCarriage!!
    }

@Suppress("ObjectPropertyName")
private var _BabyCarriage: ImageVector? = null
