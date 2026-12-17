package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Visa: ImageVector
    get() {
        if (_Visa != null) {
            return _Visa!!
        }
        _Visa = ImageVector.Builder(
            name = "Visa",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.112f, 8.262f)
                lineTo(5.97f, 15.758f)
                horizontalLineTo(3.92f)
                lineTo(2.374f, 9.775f)
                curveToRelative(-0.094f, -0.368f, -0.175f, -0.503f, -0.461f, -0.658f)
                curveTo(1.447f, 8.864f, 0.677f, 8.627f, 0f, 8.479f)
                lineToRelative(0.046f, -0.217f)
                horizontalLineToRelative(3.3f)
                arcToRelative(0.904f, 0.904f, 0f, false, true, 0.894f, 0.764f)
                lineToRelative(0.817f, 4.338f)
                lineToRelative(2.018f, -5.102f)
                close()
                moveToRelative(8.033f, 5.049f)
                curveToRelative(0.008f, -1.979f, -2.736f, -2.088f, -2.717f, -2.972f)
                curveToRelative(0.006f, -0.269f, 0.262f, -0.555f, 0.822f, -0.628f)
                arcToRelative(3.66f, 3.66f, 0f, false, true, 1.913f, 0.336f)
                lineToRelative(0.34f, -1.59f)
                arcToRelative(5.207f, 5.207f, 0f, false, false, -1.814f, -0.333f)
                curveToRelative(-1.917f, 0f, -3.266f, 1.02f, -3.278f, 2.479f)
                curveToRelative(-0.012f, 1.079f, 0.963f, 1.68f, 1.698f, 2.04f)
                curveToRelative(0.756f, 0.367f, 1.01f, 0.603f, 1.006f, 0.931f)
                curveToRelative(-0.005f, 0.504f, -0.602f, 0.725f, -1.16f, 0.734f)
                curveToRelative(-0.975f, 0.015f, -1.54f, -0.263f, -1.992f, -0.473f)
                lineToRelative(-0.351f, 1.642f)
                curveToRelative(0.453f, 0.208f, 1.289f, 0.39f, 2.156f, 0.398f)
                curveToRelative(2.037f, 0f, 3.37f, -1.006f, 3.377f, -2.564f)
                moveToRelative(5.061f, 2.447f)
                horizontalLineTo(24f)
                lineToRelative(-1.565f, -7.496f)
                horizontalLineToRelative(-1.656f)
                arcToRelative(0.883f, 0.883f, 0f, false, false, -0.826f, 0.55f)
                lineToRelative(-2.909f, 6.946f)
                horizontalLineToRelative(2.036f)
                lineToRelative(0.405f, -1.12f)
                horizontalLineToRelative(2.488f)
                close()
                moveToRelative(-2.163f, -2.656f)
                lineToRelative(1.02f, -2.815f)
                lineToRelative(0.588f, 2.815f)
                close()
                moveToRelative(-8.16f, -4.84f)
                lineToRelative(-1.603f, 7.496f)
                horizontalLineTo(8.34f)
                lineToRelative(1.605f, -7.496f)
                close()
            }
        }.build()
        return _Visa!!
    }

@Suppress("ObjectPropertyName")
private var _Visa: ImageVector? = null
