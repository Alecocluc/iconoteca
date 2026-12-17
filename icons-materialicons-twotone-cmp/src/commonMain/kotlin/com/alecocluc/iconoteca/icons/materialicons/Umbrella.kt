package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.Umbrella: ImageVector
    get() {
        if (_Umbrella != null) {
            return _Umbrella!!
        }
        _Umbrella = ImageVector.Builder(
            name = "Umbrella",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveToRelative(13.28f, 8.5f)
                lineToRelative(0.76f, 0.58f)
                lineToRelative(0.92f, -0.23f)
                lineTo(13f, 14.8f)
                verticalLineTo(8.29f)
                lineToRelative(0.28f, 0.21f)
                close()
                moveToRelative(-4.25f, 0.36f)
                lineTo(11f, 14.8f)
                verticalLineTo(8.29f)
                lineToRelative(-0.28f, 0.21f)
                lineToRelative(-0.76f, 0.59f)
                lineToRelative(-0.93f, -0.23f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.5f, 6.92f)
                lineTo(13f, 5.77f)
                verticalLineTo(3.4f)
                curveToRelative(0f, -0.26f, 0.22f, -0.48f, 0.5f, -0.48f)
                reflectiveCurveToRelative(0.5f, 0.21f, 0.5f, 0.48f)
                verticalLineTo(4f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-0.6f)
                curveTo(16f, 2.07f, 14.88f, 1f, 13.5f, 1f)
                reflectiveCurveTo(11f, 2.07f, 11f, 3.4f)
                verticalLineToRelative(2.37f)
                lineTo(9.5f, 6.92f)
                lineTo(6f, 6.07f)
                lineToRelative(5.05f, 15.25f)
                curveToRelative(0.15f, 0.45f, 0.55f, 0.68f, 0.95f, 0.68f)
                reflectiveCurveToRelative(0.8f, -0.23f, 0.95f, -0.69f)
                lineTo(18f, 6.07f)
                lineToRelative(-3.5f, 0.85f)
                close()
                moveTo(13.28f, 8.5f)
                lineToRelative(0.76f, 0.58f)
                lineToRelative(0.92f, -0.23f)
                lineTo(13f, 14.8f)
                verticalLineTo(8.29f)
                lineToRelative(0.28f, 0.21f)
                close()
                moveToRelative(-3.32f, 0.59f)
                lineToRelative(0.76f, -0.58f)
                lineToRelative(0.28f, -0.22f)
                verticalLineToRelative(6.51f)
                lineTo(9.03f, 8.86f)
                lineToRelative(0.93f, 0.23f)
                close()
            }
        }.build()
        return _Umbrella!!
    }

@Suppress("ObjectPropertyName")
private var _Umbrella: ImageVector? = null
