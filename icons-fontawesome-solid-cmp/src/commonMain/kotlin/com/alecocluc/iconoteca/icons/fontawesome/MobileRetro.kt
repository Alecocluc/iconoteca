package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.MobileRetro: ImageVector
    get() {
        if (_MobileRetro != null) {
            return _MobileRetro!!
        }
        _MobileRetro = ImageVector.Builder(
            name = "MobileRetro",
            defaultWidth = 384.dp,
            defaultHeight = 512.dp,
            viewportWidth = 384f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16f, 64f)
                curveTo(16f, 28.7f, 44.7f, 0f, 80f, 0f)
                lineTo(304f, 0f)
                curveToRelative(35.3f, 0f, 64f, 28.7f, 64f, 64f)
                lineToRelative(0f, 384f)
                curveToRelative(0f, 35.3f, -28.7f, 64f, -64f, 64f)
                lineTo(80f, 512f)
                curveToRelative(-35.3f, 0f, -64f, -28.7f, -64f, -64f)
                lineTo(16f, 64f)
                close()
                moveToRelative(80f, 96f)
                lineToRelative(0f, 64f)
                curveToRelative(0f, 17.7f, 14.3f, 32f, 32f, 32f)
                lineToRelative(128f, 0f)
                curveToRelative(17.7f, 0f, 32f, -14.3f, 32f, -32f)
                lineToRelative(0f, -64f)
                curveToRelative(0f, -17.7f, -14.3f, -32f, -32f, -32f)
                lineToRelative(-128f, 0f)
                curveToRelative(-17.7f, 0f, -32f, 14.3f, -32f, 32f)
                close()
                moveToRelative(8f, 192f)
                arcToRelative(24f, 24f, 0f, true, false, 0f, -48f)
                arcToRelative(24f, 24f, 0f, true, false, 0f, 48f)
                close()
                moveToRelative(24f, 72f)
                curveToRelative(0f, -13.3f, -10.7f, -24f, -24f, -24f)
                reflectiveCurveToRelative(-24f, 10.7f, -24f, 24f)
                reflectiveCurveToRelative(10.7f, 24f, 24f, 24f)
                reflectiveCurveToRelative(24f, -10.7f, 24f, -24f)
                close()
                moveToRelative(64f, -72f)
                arcToRelative(24f, 24f, 0f, true, false, 0f, -48f)
                arcToRelative(24f, 24f, 0f, true, false, 0f, 48f)
                close()
                moveToRelative(24f, 72f)
                curveToRelative(0f, -13.3f, -10.7f, -24f, -24f, -24f)
                reflectiveCurveToRelative(-24f, 10.7f, -24f, 24f)
                reflectiveCurveToRelative(10.7f, 24f, 24f, 24f)
                reflectiveCurveToRelative(24f, -10.7f, 24f, -24f)
                close()
                moveToRelative(64f, -72f)
                arcToRelative(24f, 24f, 0f, true, false, 0f, -48f)
                arcToRelative(24f, 24f, 0f, true, false, 0f, 48f)
                close()
                moveToRelative(24f, 72f)
                curveToRelative(0f, -13.3f, -10.7f, -24f, -24f, -24f)
                reflectiveCurveToRelative(-24f, 10.7f, -24f, 24f)
                reflectiveCurveToRelative(10.7f, 24f, 24f, 24f)
                reflectiveCurveToRelative(24f, -10.7f, 24f, -24f)
                close()
                moveTo(168f, 40f)
                curveToRelative(-13.3f, 0f, -24f, 10.7f, -24f, 24f)
                reflectiveCurveToRelative(10.7f, 24f, 24f, 24f)
                lineToRelative(48f, 0f)
                curveToRelative(13.3f, 0f, 24f, -10.7f, 24f, -24f)
                reflectiveCurveToRelative(-10.7f, -24f, -24f, -24f)
                lineToRelative(-48f, 0f)
                close()
            }
        }.build()
        return _MobileRetro!!
    }

@Suppress("ObjectPropertyName")
private var _MobileRetro: ImageVector? = null
