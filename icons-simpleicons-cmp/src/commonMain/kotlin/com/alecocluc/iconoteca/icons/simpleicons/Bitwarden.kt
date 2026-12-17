package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Bitwarden: ImageVector
    get() {
        if (_Bitwarden != null) {
            return _Bitwarden!!
        }
        _Bitwarden = ImageVector.Builder(
            name = "Bitwarden",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21.722f, 0.296f)
                arcTo(0.964f, 0.964f, 0f, false, false, 21.018f, 0f)
                horizontalLineTo(2.982f)
                arcToRelative(0.959f, 0.959f, 0f, false, false, -0.703f, 0.296f)
                arcToRelative(0.96f, 0.96f, 0f, false, false, -0.297f, 0.702f)
                verticalLineToRelative(12f)
                curveToRelative(0f, 0.895f, 0.174f, 1.783f, 0.523f, 2.665f)
                curveToRelative(0.349f, 0.88f, 0.783f, 1.66f, 1.3f, 2.345f)
                curveToRelative(0.517f, 0.68f, 1.132f, 1.346f, 1.848f, 1.993f)
                arcToRelative(21.807f, 21.807f, 0f, false, false, 1.98f, 1.609f)
                curveToRelative(0.605f, 0.427f, 1.235f, 0.83f, 1.893f, 1.212f)
                curveToRelative(0.657f, 0.381f, 1.125f, 0.638f, 1.4f, 0.772f)
                curveToRelative(0.276f, 0.134f, 0.5f, 0.241f, 0.664f, 0.311f)
                arcToRelative(0.916f, 0.916f, 0f, false, false, 0.814f, 0f)
                curveToRelative(0.168f, -0.073f, 0.389f, -0.177f, 0.667f, -0.311f)
                curveToRelative(0.275f, -0.134f, 0.743f, -0.394f, 1.401f, -0.772f)
                arcToRelative(25.305f, 25.305f, 0f, false, false, 1.894f, -1.212f)
                arcTo(21.891f, 21.891f, 0f, false, false, 18.348f, 20f)
                curveToRelative(0.716f, -0.647f, 1.33f, -1.31f, 1.847f, -1.993f)
                reflectiveCurveToRelative(0.949f, -1.463f, 1.3f, -2.345f)
                curveToRelative(0.35f, -0.879f, 0.524f, -1.767f, 0.524f, -2.665f)
                verticalLineTo(1.001f)
                arcToRelative(0.95f, 0.95f, 0f, false, false, -0.297f, -0.705f)
                close()
                moveToRelative(-2.325f, 12.815f)
                curveToRelative(0f, 4.344f, -7.397f, 8.087f, -7.397f, 8.087f)
                verticalLineTo(2.57f)
                horizontalLineToRelative(7.397f)
                verticalLineToRelative(10.54f)
                close()
            }
        }.build()
        return _Bitwarden!!
    }

@Suppress("ObjectPropertyName")
private var _Bitwarden: ImageVector? = null
