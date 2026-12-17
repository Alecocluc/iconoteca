package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.NearbyError: ImageVector
    get() {
        if (_NearbyError != null) {
            return _NearbyError!!
        }
        _NearbyError = ImageVector.Builder(
            name = "NearbyError",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(11.29f, 8.28f)
                lineToRelative(-3.01f, 3.01f)
                arcToRelative(0.996f, 0.996f, 0f, false, false, 0f, 1.41f)
                lineToRelative(3.01f, 3.01f)
                curveToRelative(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0f)
                lineToRelative(3.01f, -3.01f)
                arcToRelative(0.996f, 0.996f, 0f, false, false, 0f, -1.41f)
                lineTo(12.7f, 8.28f)
                arcToRelative(0.996f, 0.996f, 0f, false, false, -1.41f, 0f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(10.59f, 2.59f)
                lineToRelative(-8.01f, 8f)
                curveToRelative(-0.78f, 0.78f, -0.78f, 2.05f, 0f, 2.83f)
                lineToRelative(8.01f, 8f)
                curveToRelative(0.78f, 0.78f, 2.05f, 0.78f, 2.83f, 0f)
                lineToRelative(4.58f, -4.6f)
                verticalLineTo(13.2f)
                lineToRelative(-6f, 6f)
                lineTo(4.79f, 12f)
                lineTo(12f, 4.79f)
                lineToRelative(6f, 6f)
                verticalLineTo(7.17f)
                lineToRelative(-4.58f, -4.58f)
                curveToRelative(-0.78f, -0.79f, -2.05f, -0.79f, -2.83f, 0f)
                close()
                moveTo(20f, 11f)
                verticalLineToRelative(6f)
                curveToRelative(0f, 0.55f, 0.45f, 1f, 1f, 1f)
                reflectiveCurveToRelative(1f, -0.45f, 1f, -1f)
                verticalLineToRelative(-6f)
                curveToRelative(0f, -0.55f, -0.45f, -1f, -1f, -1f)
                reflectiveCurveToRelative(-1f, 0.45f, -1f, 1f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20f, 21f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                close()
            }
        }.build()
        return _NearbyError!!
    }

@Suppress("ObjectPropertyName")
private var _NearbyError: ImageVector? = null
