package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.CleanHands: ImageVector
    get() {
        if (_CleanHands != null) {
            return _CleanHands!!
        }
        _CleanHands = ImageVector.Builder(
            name = "CleanHands",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(14.99f, 7f)
                lineToRelative(1.37f, -0.63f)
                lineToRelative(0.63f, -1.37f)
                lineToRelative(0.63f, 1.37f)
                lineToRelative(1.37f, 0.63f)
                lineToRelative(-1.37f, 0.63f)
                lineTo(16.99f, 9f)
                lineToRelative(-0.63f, -1.37f)
                lineTo(14.99f, 7f)
                close()
                moveTo(20f, 14f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                curveToRelative(0f, -0.78f, -0.99f, -2.44f, -1.58f, -3.36f)
                arcToRelative(0.496f, 0.496f, 0f, false, false, -0.84f, 0f)
                curveTo(18.99f, 9.56f, 18f, 11.22f, 18f, 12f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                close()
                moveTo(9.24f, 9.5f)
                lineTo(15f, 11.65f)
                verticalLineTo(11f)
                arcToRelative(5f, 5f, 0f, false, false, -4f, -4.9f)
                verticalLineTo(4f)
                horizontalLineToRelative(2f)
                curveToRelative(0.35f, 0f, 0.68f, 0.06f, 1f, 0.18f)
                curveToRelative(0.37f, 0.13f, 0.78f, 0.05f, 1.05f, -0.22f)
                curveToRelative(0.51f, -0.51f, 0.34f, -1.39f, -0.33f, -1.64f)
                curveTo(14.19f, 2.11f, 13.61f, 2f, 13f, 2f)
                horizontalLineTo(8.5f)
                curveToRelative(-0.55f, 0f, -1f, 0.45f, -1f, 1f)
                reflectiveCurveToRelative(0.45f, 1f, 1f, 1f)
                horizontalLineTo(9f)
                verticalLineToRelative(2.11f)
                curveToRelative(-1.78f, 0.37f, -3.2f, 1.68f, -3.75f, 3.39f)
                horizontalLineToRelative(3.99f)
                close()
                moveTo(3f, 11f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                verticalLineToRelative(7f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                reflectiveCurveToRelative(2f, -0.9f, 2f, -2f)
                verticalLineToRelative(-7f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                close()
                moveToRelative(16.99f, 6f)
                horizontalLineToRelative(-6.83f)
                arcToRelative(0.96f, 0.96f, 0f, false, true, -0.33f, -0.06f)
                lineToRelative(-1.47f, -0.51f)
                arcToRelative(0.49f, 0.49f, 0f, false, true, -0.3f, -0.63f)
                curveToRelative(0.09f, -0.26f, 0.38f, -0.4f, 0.64f, -0.3f)
                lineToRelative(1.12f, 0.43f)
                curveToRelative(0.11f, 0.04f, 0.24f, 0.07f, 0.36f, 0.07f)
                horizontalLineToRelative(2.63f)
                curveToRelative(0.65f, 0f, 1.18f, -0.53f, 1.18f, -1.18f)
                curveToRelative(0f, -0.49f, -0.31f, -0.93f, -0.77f, -1.11f)
                lineTo(9.3f, 11.13f)
                curveToRelative(-0.22f, -0.09f, -0.46f, -0.13f, -0.7f, -0.13f)
                horizontalLineTo(7f)
                verticalLineToRelative(9.02f)
                lineToRelative(6.37f, 1.81f)
                curveToRelative(0.41f, 0.12f, 0.85f, 0.1f, 1.25f, -0.05f)
                lineTo(22f, 19f)
                curveToRelative(0f, -1.11f, -0.9f, -2f, -2.01f, -2f)
                close()
            }
        }.build()
        return _CleanHands!!
    }

@Suppress("ObjectPropertyName")
private var _CleanHands: ImageVector? = null
