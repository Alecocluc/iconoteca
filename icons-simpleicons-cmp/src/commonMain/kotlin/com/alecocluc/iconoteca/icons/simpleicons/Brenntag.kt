package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Brenntag: ImageVector
    get() {
        if (_Brenntag != null) {
            return _Brenntag!!
        }
        _Brenntag = ImageVector.Builder(
            name = "Brenntag",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19.7305f, 12.01f)
                curveToRelative(-0.768f, 0.959f, -1.899f, 1.8775f, -3.2745f, 2.421f)
                curveToRelative(0.828f, 1.02f, 1.246f, 2.156f, 0.9445f, 3.337f)
                curveToRelative(-0.2875f, 1.1275f, -1.3655f, 2.228f, -2.9f, 2.228f)
                horizontalLineTo(6.5f)
                verticalLineToRelative(-5.999f)
                horizontalLineToRelative(7f)
                curveToRelative(3.86f, 0f, 7f, -3.1395f, 7f, -6.9985f)
                reflectiveCurveTo(17.36f, 0f, 13.5f, 0f)
                horizontalLineToRelative(-11f)
                verticalLineToRelative(8.998f)
                horizontalLineToRelative(4f)
                verticalLineTo(3.999f)
                horizontalLineToRelative(7f)
                curveToRelative(1.655f, 0f, 3f, 1.3445f, 3f, 2.9995f)
                reflectiveCurveToRelative(-1.345f, 2.9995f, -3f, 2.9995f)
                horizontalLineToRelative(-11f)
                verticalLineTo(24f)
                horizontalLineToRelative(12f)
                curveToRelative(3.86f, 0f, 7f, -3.1395f, 7f, -6.9985f)
                curveToRelative(0f, -1.712f, -0.4815f, -3.634f, -1.7695f, -4.9915f)
            }
        }.build()
        return _Brenntag!!
    }

@Suppress("ObjectPropertyName")
private var _Brenntag: ImageVector? = null
