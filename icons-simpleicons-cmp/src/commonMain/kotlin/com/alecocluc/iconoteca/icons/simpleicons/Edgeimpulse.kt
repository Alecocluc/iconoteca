package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Edgeimpulse: ImageVector
    get() {
        if (_Edgeimpulse != null) {
            return _Edgeimpulse!!
        }
        _Edgeimpulse = ImageVector.Builder(
            name = "Edgeimpulse",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16.008f, 10.287f)
                horizontalLineToRelative(4.51f)
                lineToRelative(1.348f, 3.53f)
                horizontalLineToRelative(-5.858f)
                curveToRelative(-0.979f, 0f, -1.772f, -0.79f, -1.772f, -1.766f)
                reflectiveCurveToRelative(0.793f, -1.766f, 1.772f, -1.766f)
                verticalLineToRelative(0.002f)
                close()
                moveTo(0.677f, 12.049f)
                arcToRelative(1.77f, 1.77f, 0f, false, true, 1.773f, -1.766f)
                horizontalLineToRelative(8.597f)
                arcToRelative(1.77f, 1.77f, 0f, false, true, 1.772f, 1.766f)
                curveToRelative(0f, 0.976f, -0.793f, 1.766f, -1.772f, 1.766f)
                horizontalLineTo(2.45f)
                curveToRelative(-0.98f, 0f, -1.773f, -0.79f, -1.773f, -1.766f)
                close()
                moveTo(24f, 19.613f)
                horizontalLineTo(4.448f)
                arcToRelative(2.515f, 2.515f, 0f, false, true, -1.93f, 0.899f)
                arcTo(2.514f, 2.514f, 0f, false, true, 0f, 18.002f)
                arcToRelative(2.514f, 2.514f, 0f, false, true, 2.518f, -2.509f)
                curveToRelative(0.775f, 0f, 1.467f, 0.351f, 1.93f, 0.899f)
                horizontalLineToRelative(18.321f)
                lineTo(24f, 19.613f)
                close()
                moveTo(19.594f, 7.655f)
                horizontalLineTo(4.404f)
                arcToRelative(2.51f, 2.51f, 0f, false, true, -1.886f, 0.852f)
                arcTo(2.514f, 2.514f, 0f, false, true, 0f, 5.998f)
                arcToRelative(2.514f, 2.514f, 0f, false, true, 2.518f, -2.51f)
                curveToRelative(0.797f, 0f, 1.506f, 0.371f, 1.967f, 0.946f)
                horizontalLineToRelative(13.878f)
                lineToRelative(1.231f, 3.221f)
                close()
            }
        }.build()
        return _Edgeimpulse!!
    }

@Suppress("ObjectPropertyName")
private var _Edgeimpulse: ImageVector? = null
