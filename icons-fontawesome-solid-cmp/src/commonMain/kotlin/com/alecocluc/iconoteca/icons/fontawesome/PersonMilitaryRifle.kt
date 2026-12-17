package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.PersonMilitaryRifle: ImageVector
    get() {
        if (_PersonMilitaryRifle != null) {
            return _PersonMilitaryRifle!!
        }
        _PersonMilitaryRifle = ImageVector.Builder(
            name = "PersonMilitaryRifle",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 39f)
                curveToRelative(0f, -13f, 10f, -23.8f, 22.9f, -24.9f)
                lineTo(302.7f, 1.4f)
                curveTo(312f, 0.7f, 320f, 8f, 320f, 17.4f)
                lineTo(320f, 48f)
                curveToRelative(0f, 8.8f, -7.2f, 16f, -16f, 16f)
                lineTo(153f, 64f)
                curveToRelative(-13.8f, 0f, -25f, -11.2f, -25f, -25f)
                close()
                moveToRelative(17.6f, 57f)
                lineToRelative(156.8f, 0f)
                curveToRelative(1f, 5.2f, 1.6f, 10.5f, 1.6f, 16f)
                curveToRelative(0f, 44.2f, -35.8f, 80f, -80f, 80f)
                reflectiveCurveToRelative(-80f, -35.8f, -80f, -80f)
                curveToRelative(0f, -5.5f, 0.6f, -10.8f, 1.6f, -16f)
                close()
                moveToRelative(228f, 364.3f)
                lineTo(320f, 369.7f)
                lineTo(320f, 480f)
                curveToRelative(0f, 1.3f, -0.1f, 2.5f, -0.2f, 3.8f)
                lineTo(145.5f, 234.9f)
                curveToRelative(16.6f, -7.1f, 34.6f, -10.9f, 53.3f, -10.9f)
                lineToRelative(50.4f, 0f)
                curveToRelative(15.9f, 0f, 31.3f, 2.8f, 45.8f, 7.9f)
                lineTo(389.9f, 67.7f)
                curveToRelative(-7.7f, -4.4f, -10.3f, -14.2f, -5.9f, -21.9f)
                reflectiveCurveToRelative(14.2f, -10.3f, 21.9f, -5.9f)
                lineToRelative(27.7f, 16f)
                curveToRelative(7.7f, 4.4f, 10.3f, 14.2f, 5.9f, 21.9f)
                lineToRelative(-55.5f, 96.1f)
                lineToRelative(1.6f, 0.9f)
                curveToRelative(15.3f, 8.8f, 20.6f, 28.4f, 11.7f, 43.7f)
                lineTo(360.7f, 282f)
                curveToRelative(2f, 2.8f, 3.9f, 5.8f, 5.7f, 8.8f)
                lineToRelative(76.1f, 128.8f)
                curveToRelative(11.2f, 19f, 4.9f, 43.5f, -14.1f, 54.8f)
                reflectiveCurveToRelative(-43.5f, 4.9f, -54.8f, -14.1f)
                close()
                moveTo(288f, 512f)
                lineToRelative(-128f, 0f)
                curveToRelative(-17.7f, 0f, -32f, -14.3f, -32f, -32f)
                lineToRelative(0f, -110.3f)
                lineToRelative(-53.6f, 90.6f)
                curveToRelative(-11.2f, 19f, -35.8f, 25.3f, -54.8f, 14.1f)
                reflectiveCurveTo(-5.7f, 438.7f, 5.6f, 419.7f)
                lineTo(81.7f, 290.8f)
                curveToRelative(9.4f, -15.8f, 21.7f, -29.3f, 36f, -40f)
                lineTo(299.1f, 510f)
                curveToRelative(-3.5f, 1.3f, -7.2f, 2f, -11.1f, 2f)
                close()
                moveTo(264f, 320f)
                arcToRelative(24f, 24f, 0f, true, false, 0f, -48f)
                arcToRelative(24f, 24f, 0f, true, false, 0f, 48f)
                close()
            }
        }.build()
        return _PersonMilitaryRifle!!
    }

@Suppress("ObjectPropertyName")
private var _PersonMilitaryRifle: ImageVector? = null
