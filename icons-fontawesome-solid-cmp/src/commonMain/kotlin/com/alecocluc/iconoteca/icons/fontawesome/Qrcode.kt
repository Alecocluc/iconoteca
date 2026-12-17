package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Qrcode: ImageVector
    get() {
        if (_Qrcode != null) {
            return _Qrcode!!
        }
        _Qrcode = ImageVector.Builder(
            name = "Qrcode",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(64f, 160f)
                lineToRelative(64f, 0f)
                lineToRelative(0f, -64f)
                lineToRelative(-64f, 0f)
                lineToRelative(0f, 64f)
                close()
                moveTo(0f, 80f)
                curveTo(0f, 53.5f, 21.5f, 32f, 48f, 32f)
                lineToRelative(96f, 0f)
                curveToRelative(26.5f, 0f, 48f, 21.5f, 48f, 48f)
                lineToRelative(0f, 96f)
                curveToRelative(0f, 26.5f, -21.5f, 48f, -48f, 48f)
                lineToRelative(-96f, 0f)
                curveToRelative(-26.5f, 0f, -48f, -21.5f, -48f, -48f)
                lineTo(0f, 80f)
                close()
                moveTo(64f, 416f)
                lineToRelative(64f, 0f)
                lineToRelative(0f, -64f)
                lineToRelative(-64f, 0f)
                lineToRelative(0f, 64f)
                close()
                moveTo(0f, 336f)
                curveToRelative(0f, -26.5f, 21.5f, -48f, 48f, -48f)
                lineToRelative(96f, 0f)
                curveToRelative(26.5f, 0f, 48f, 21.5f, 48f, 48f)
                lineToRelative(0f, 96f)
                curveToRelative(0f, 26.5f, -21.5f, 48f, -48f, 48f)
                lineToRelative(-96f, 0f)
                curveToRelative(-26.5f, 0f, -48f, -21.5f, -48f, -48f)
                lineToRelative(0f, -96f)
                close()
                moveTo(320f, 96f)
                lineToRelative(0f, 64f)
                lineToRelative(64f, 0f)
                lineToRelative(0f, -64f)
                lineToRelative(-64f, 0f)
                close()
                moveTo(304f, 32f)
                lineToRelative(96f, 0f)
                curveToRelative(26.5f, 0f, 48f, 21.5f, 48f, 48f)
                lineToRelative(0f, 96f)
                curveToRelative(0f, 26.5f, -21.5f, 48f, -48f, 48f)
                lineToRelative(-96f, 0f)
                curveToRelative(-26.5f, 0f, -48f, -21.5f, -48f, -48f)
                lineToRelative(0f, -96f)
                curveToRelative(0f, -26.5f, 21.5f, -48f, 48f, -48f)
                close()
                moveTo(288f, 352f)
                arcToRelative(32f, 32f, 0f, true, true, 0f, -64f)
                arcToRelative(32f, 32f, 0f, true, true, 0f, 64f)
                close()
                moveToRelative(0f, 64f)
                curveToRelative(17.7f, 0f, 32f, 14.3f, 32f, 32f)
                reflectiveCurveToRelative(-14.3f, 32f, -32f, 32f)
                reflectiveCurveToRelative(-32f, -14.3f, -32f, -32f)
                reflectiveCurveToRelative(14.3f, -32f, 32f, -32f)
                close()
                moveToRelative(96f, 32f)
                curveToRelative(0f, -17.7f, 14.3f, -32f, 32f, -32f)
                reflectiveCurveToRelative(32f, 14.3f, 32f, 32f)
                reflectiveCurveToRelative(-14.3f, 32f, -32f, 32f)
                reflectiveCurveToRelative(-32f, -14.3f, -32f, -32f)
                close()
                moveToRelative(32f, -96f)
                arcToRelative(32f, 32f, 0f, true, true, 0f, -64f)
                arcToRelative(32f, 32f, 0f, true, true, 0f, 64f)
                close()
                moveToRelative(-32f, 32f)
                arcToRelative(32f, 32f, 0f, true, true, -64f, 0f)
                arcToRelative(32f, 32f, 0f, true, true, 64f, 0f)
                close()
            }
        }.build()
        return _Qrcode!!
    }

@Suppress("ObjectPropertyName")
private var _Qrcode: ImageVector? = null
