package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.Phishing: ImageVector
    get() {
        if (_Phishing != null) {
            return _Phishing!!
        }
        _Phishing = ImageVector.Builder(
            name = "Phishing",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19f, 9f)
                curveToRelative(0f, -1.3f, -0.84f, -2.4f, -2f, -2.82f)
                verticalLineTo(3f)
                curveToRelative(0f, -0.55f, -0.45f, -1f, -1f, -1f)
                reflectiveCurveToRelative(-1f, 0.45f, -1f, 1f)
                verticalLineToRelative(3.18f)
                curveTo(13.84f, 6.6f, 13f, 7.7f, 13f, 9f)
                reflectiveCurveToRelative(0.84f, 2.4f, 2f, 2.82f)
                verticalLineToRelative(3.01f)
                curveToRelative(0f, 2.09f, -1.52f, 3.96f, -3.6f, 4.16f)
                curveTo(9.02f, 19.21f, 7f, 17.34f, 7f, 15f)
                verticalLineToRelative(-1f)
                horizontalLineToRelative(1.79f)
                curveToRelative(0.45f, 0f, 0.67f, -0.54f, 0.35f, -0.85f)
                lineToRelative(-3.29f, -3.3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.85f, 0.36f)
                verticalLineToRelative(4.58f)
                curveToRelative(0f, 3.05f, 2.19f, 5.77f, 5.21f, 6.16f)
                curveTo(13.87f, 21.42f, 17f, 18.57f, 17f, 15f)
                verticalLineToRelative(-3.18f)
                curveToRelative(1.16f, -0.42f, 2f, -1.52f, 2f, -2.82f)
                close()
                moveToRelative(-3f, 1f)
                curveToRelative(-0.55f, 0f, -1f, -0.45f, -1f, -1f)
                reflectiveCurveToRelative(0.45f, -1f, 1f, -1f)
                reflectiveCurveToRelative(1f, 0.45f, 1f, 1f)
                reflectiveCurveToRelative(-0.45f, 1f, -1f, 1f)
                close()
            }
        }.build()
        return _Phishing!!
    }

@Suppress("ObjectPropertyName")
private var _Phishing: ImageVector? = null
