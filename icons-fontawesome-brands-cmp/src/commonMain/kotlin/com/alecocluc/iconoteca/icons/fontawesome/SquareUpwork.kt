package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.SquareUpwork: ImageVector
    get() {
        if (_SquareUpwork != null) {
            return _SquareUpwork!!
        }
        _SquareUpwork = ImageVector.Builder(
            name = "SquareUpwork",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(56f, 32f)
                lineToRelative(336f, 0f)
                curveToRelative(30.9f, 0f, 56f, 25.1f, 56f, 56f)
                lineToRelative(0f, 336f)
                curveToRelative(0f, 30.9f, -25.1f, 56f, -56f, 56f)
                lineTo(56f, 480f)
                curveToRelative(-30.9f, 0f, -56f, -25.1f, -56f, -56f)
                lineTo(0f, 88f)
                curveTo(0f, 57.1f, 25.1f, 32f, 56f, 32f)
                close()
                moveTo(270.9f, 274.2f)
                curveToRelative(6.6f, -52.9f, 25.9f, -69.5f, 51.4f, -69.5f)
                curveToRelative(25.3f, 0f, 44.9f, 20.2f, 44.9f, 49.7f)
                reflectiveCurveToRelative(-19.7f, 49.7f, -44.9f, 49.7f)
                curveToRelative(-27.9f, 0f, -46.3f, -21.5f, -51.4f, -29.9f)
                close()
                moveToRelative(-26.7f, -41.8f)
                curveToRelative(-8.2f, -15.5f, -14.3f, -36.3f, -19.2f, -55.6f)
                lineToRelative(-62.9f, 0f)
                lineToRelative(0f, 78.1f)
                curveToRelative(0f, 28.4f, -12.9f, 49.4f, -38.2f, 49.4f)
                reflectiveCurveTo(84.1f, 283.4f, 84.1f, 255f)
                lineToRelative(0.3f, -78.1f)
                lineToRelative(-36.2f, 0f)
                lineToRelative(0f, 78.1f)
                curveToRelative(0f, 22.8f, 7.4f, 43.5f, 20.9f, 58.2f)
                curveToRelative(13.9f, 15.2f, 32.8f, 23.2f, 54.8f, 23.2f)
                curveToRelative(43.7f, 0f, 74.2f, -33.5f, 74.2f, -81.5f)
                lineToRelative(0f, -52.5f)
                curveToRelative(4.6f, 17.3f, 15.4f, 50.5f, 36.2f, 79.7f)
                lineToRelative(-19.3f, 110.5f)
                lineToRelative(36.8f, 0f)
                lineToRelative(12.8f, -78.4f)
                curveToRelative(4.2f, 3.5f, 8.7f, 6.6f, 13.4f, 9.4f)
                curveToRelative(12.3f, 7.8f, 26.4f, 12.2f, 40.9f, 12.6f)
                lineToRelative(3.4f, 0f)
                curveToRelative(45.1f, 0f, 80.9f, -34.9f, 80.9f, -81.9f)
                reflectiveCurveToRelative(-35.9f, -82.2f, -80.9f, -82.2f)
                curveToRelative(-45.4f, 0f, -70.9f, 29.7f, -78.1f, 60.1f)
                lineToRelative(0f, 0.2f)
                close()
            }
        }.build()
        return _SquareUpwork!!
    }

@Suppress("ObjectPropertyName")
private var _SquareUpwork: ImageVector? = null
