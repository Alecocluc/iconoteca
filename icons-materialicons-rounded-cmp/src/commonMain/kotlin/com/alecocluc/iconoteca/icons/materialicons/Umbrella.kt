package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.Umbrella: ImageVector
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
            ) {
                moveToRelative(17.12f, 6.28f)
                lineToRelative(-2.62f, 0.64f)
                lineTo(13f, 5.77f)
                verticalLineTo(3.4f)
                curveToRelative(0f, -0.26f, 0.22f, -0.48f, 0.5f, -0.48f)
                curveToRelative(0.23f, 0f, 0.43f, 0.16f, 0.49f, 0.36f)
                curveToRelative(0.11f, 0.42f, 0.5f, 0.72f, 0.95f, 0.72f)
                curveToRelative(0.55f, 0f, 1f, -0.45f, 1f, -1f)
                curveToRelative(0f, -0.1f, -0.02f, -0.2f, -0.05f, -0.3f)
                curveToRelative(-0.3f, -0.98f, -1.26f, -1.7f, -2.39f, -1.7f)
                curveTo(12.12f, 1f, 11f, 2.07f, 11f, 3.4f)
                verticalLineToRelative(2.37f)
                lineTo(9.5f, 6.92f)
                lineToRelative(-2.62f, -0.64f)
                arcToRelative(0.505f, 0.505f, 0f, false, false, -0.6f, 0.64f)
                lineToRelative(4.77f, 14.39f)
                curveToRelative(0.15f, 0.46f, 0.55f, 0.69f, 0.95f, 0.69f)
                reflectiveCurveToRelative(0.8f, -0.23f, 0.95f, -0.69f)
                lineToRelative(4.77f, -14.39f)
                arcToRelative(0.505f, 0.505f, 0f, false, false, -0.6f, -0.64f)
                close()
                moveTo(11f, 14.8f)
                lineTo(9.03f, 8.86f)
                lineToRelative(0.92f, 0.23f)
                lineToRelative(0.76f, -0.58f)
                lineToRelative(0.29f, -0.22f)
                verticalLineToRelative(6.51f)
                close()
                moveToRelative(2f, 0f)
                verticalLineTo(8.29f)
                lineToRelative(0.28f, 0.22f)
                lineToRelative(0.76f, 0.58f)
                lineToRelative(0.92f, -0.23f)
                lineTo(13f, 14.8f)
                close()
            }
        }.build()
        return _Umbrella!!
    }

@Suppress("ObjectPropertyName")
private var _Umbrella: ImageVector? = null
