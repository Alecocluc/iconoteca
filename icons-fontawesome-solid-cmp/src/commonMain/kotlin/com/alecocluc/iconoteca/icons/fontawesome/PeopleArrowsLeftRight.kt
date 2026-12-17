package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.PeopleArrowsLeftRight: ImageVector
    get() {
        if (_PeopleArrowsLeftRight != null) {
            return _PeopleArrowsLeftRight!!
        }
        _PeopleArrowsLeftRight = ImageVector.Builder(
            name = "PeopleArrowsLeftRight",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(32f, 64f)
                arcTo(64f, 64f, 0f, true, true, 160f, 64f)
                arcTo(64f, 64f, 0f, true, true, 32f, 64f)
                close()
                moveTo(0f, 224f)
                curveToRelative(0f, -35.3f, 28.7f, -64f, 64f, -64f)
                lineToRelative(64f, 0f)
                curveToRelative(3.2f, 0f, 6.4f, 0.2f, 9.5f, 0.7f)
                lineTo(93.1f, 205.1f)
                curveTo(65f, 233.2f, 65f, 278.8f, 93.1f, 306.9f)
                lineToRelative(56f, 56f)
                curveToRelative(3.4f, 3.4f, 7f, 6.4f, 10.9f, 9f)
                lineToRelative(0f, 92.1f)
                curveToRelative(0f, 26.5f, -21.5f, 48f, -48f, 48f)
                lineToRelative(-32f, 0f)
                curveToRelative(-26.5f, 0f, -48f, -21.5f, -48f, -48f)
                lineToRelative(0f, -120.6f)
                curveTo(12.9f, 332.4f, 0f, 311.7f, 0f, 288f)
                lineToRelative(0f, -64f)
                close()
                moveTo(352f, 64f)
                arcToRelative(64f, 64f, 0f, true, true, 128f, 0f)
                arcToRelative(64f, 64f, 0f, true, true, -128f, 0f)
                close()
                moveToRelative(66.9f, 141.1f)
                lineToRelative(-44.4f, -44.4f)
                curveToRelative(3.1f, -0.5f, 6.3f, -0.7f, 9.5f, -0.7f)
                lineToRelative(64f, 0f)
                curveToRelative(35.3f, 0f, 64f, 28.7f, 64f, 64f)
                lineToRelative(0f, 64f)
                curveToRelative(0f, 23.7f, -12.9f, 44.4f, -32f, 55.4f)
                lineTo(480f, 464f)
                curveToRelative(0f, 26.5f, -21.5f, 48f, -48f, 48f)
                lineToRelative(-32f, 0f)
                curveToRelative(-26.5f, 0f, -48f, -21.5f, -48f, -48f)
                lineToRelative(0f, -92.1f)
                curveToRelative(3.9f, -2.6f, 7.5f, -5.6f, 10.9f, -9f)
                lineToRelative(56f, -56f)
                curveToRelative(28.1f, -28.1f, 28.1f, -73.7f, 0f, -101.8f)
                close()
                moveTo(302.8f, 177.8f)
                curveToRelative(9f, -3.7f, 19.3f, -1.7f, 26.2f, 5.2f)
                lineToRelative(56f, 56f)
                curveToRelative(9.4f, 9.4f, 9.4f, 24.6f, 0f, 33.9f)
                lineToRelative(-56f, 56f)
                curveToRelative(-6.9f, 6.9f, -17.2f, 8.9f, -26.2f, 5.2f)
                reflectiveCurveTo(288f, 321.7f, 288f, 312f)
                lineToRelative(0f, -24f)
                lineToRelative(-64f, 0f)
                lineToRelative(0f, 24f)
                curveToRelative(0f, 9.7f, -5.8f, 18.5f, -14.8f, 22.2f)
                reflectiveCurveToRelative(-19.3f, 1.7f, -26.2f, -5.2f)
                lineToRelative(-56f, -56f)
                curveToRelative(-9.4f, -9.4f, -9.4f, -24.6f, 0f, -33.9f)
                lineToRelative(56f, -56f)
                curveToRelative(6.9f, -6.9f, 17.2f, -8.9f, 26.2f, -5.2f)
                reflectiveCurveTo(224f, 190.3f, 224f, 200f)
                lineToRelative(0f, 24f)
                lineToRelative(64f, 0f)
                lineToRelative(0f, -24f)
                curveToRelative(0f, -9.7f, 5.8f, -18.5f, 14.8f, -22.2f)
                close()
            }
        }.build()
        return _PeopleArrowsLeftRight!!
    }

@Suppress("ObjectPropertyName")
private var _PeopleArrowsLeftRight: ImageVector? = null
