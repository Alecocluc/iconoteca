package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.SquareJs: ImageVector
    get() {
        if (_SquareJs != null) {
            return _SquareJs!!
        }
        _SquareJs = ImageVector.Builder(
            name = "SquareJs",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(448f, 96f)
                curveToRelative(0f, -35.3f, -28.7f, -64f, -64f, -64f)
                lineTo(64f, 32f)
                curveTo(28.7f, 32f, 0f, 60.7f, 0f, 96f)
                lineTo(0f, 416f)
                curveToRelative(0f, 35.3f, 28.7f, 64f, 64f, 64f)
                lineToRelative(320f, 0f)
                curveToRelative(35.3f, 0f, 64f, -28.7f, 64f, -64f)
                lineToRelative(0f, -320f)
                close()
                moveTo(180.9f, 444.9f)
                curveToRelative(-33.7f, 0f, -53.2f, -17.4f, -63.2f, -38.5f)
                lineTo(152f, 385.7f)
                curveToRelative(6.6f, 11.7f, 12.6f, 21.6f, 27.1f, 21.6f)
                curveToRelative(13.8f, 0f, 22.6f, -5.4f, 22.6f, -26.5f)
                lineToRelative(0f, -143.1f)
                lineToRelative(42.1f, 0f)
                lineToRelative(0f, 143.7f)
                curveToRelative(0f, 43.6f, -25.6f, 63.5f, -62.9f, 63.5f)
                close()
                moveToRelative(85.8f, -43f)
                lineTo(301f, 382.1f)
                curveToRelative(9f, 14.7f, 20.8f, 25.6f, 41.5f, 25.6f)
                curveToRelative(17.4f, 0f, 28.6f, -8.7f, 28.6f, -20.8f)
                curveToRelative(0f, -14.4f, -11.4f, -19.5f, -30.7f, -28f)
                lineToRelative(-10.5f, -4.5f)
                curveToRelative(-30.4f, -12.9f, -50.5f, -29.2f, -50.5f, -63.5f)
                curveToRelative(0f, -31.6f, 24.1f, -55.6f, 61.6f, -55.6f)
                curveToRelative(26.8f, 0f, 46f, 9.3f, 59.8f, 33.7f)
                lineTo(368f, 290f)
                curveToRelative(-7.2f, -12.9f, -15f, -18f, -27.1f, -18f)
                curveToRelative(-12.3f, 0f, -20.1f, 7.8f, -20.1f, 18f)
                curveToRelative(0f, 12.6f, 7.8f, 17.7f, 25.9f, 25.6f)
                lineToRelative(10.5f, 4.5f)
                curveToRelative(35.8f, 15.3f, 55.9f, 31f, 55.9f, 66.2f)
                curveToRelative(0f, 37.8f, -29.8f, 58.6f, -69.7f, 58.6f)
                curveToRelative(-39.1f, 0f, -64.4f, -18.6f, -76.7f, -43f)
                close()
            }
        }.build()
        return _SquareJs!!
    }

@Suppress("ObjectPropertyName")
private var _SquareJs: ImageVector? = null
