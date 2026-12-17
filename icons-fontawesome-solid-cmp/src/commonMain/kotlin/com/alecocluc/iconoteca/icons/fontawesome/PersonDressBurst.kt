package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.PersonDressBurst: ImageVector
    get() {
        if (_PersonDressBurst != null) {
            return _PersonDressBurst!!
        }
        _PersonDressBurst = ImageVector.Builder(
            name = "PersonDressBurst",
            defaultWidth = 640.dp,
            defaultHeight = 512.dp,
            viewportWidth = 640f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(208f, 40.1f)
                curveToRelative(13.3f, 0f, 24f, -10.7f, 24f, -24f)
                lineToRelative(0f, -48f)
                curveToRelative(0f, -13.3f, -10.7f, -24f, -24f, -24f)
                reflectiveCurveToRelative(-24f, 10.7f, -24f, 24f)
                lineToRelative(0f, 48f)
                curveToRelative(0f, 13.3f, 10.7f, 24f, 24f, 24f)
                close()
                moveTo(8f, 144.1f)
                curveToRelative(0f, 13.3f, 10.7f, 24f, 24f, 24f)
                lineToRelative(48f, 0f)
                curveToRelative(13.3f, 0f, 24f, -10.7f, 24f, -24f)
                reflectiveCurveToRelative(-10.7f, -24f, -24f, -24f)
                lineToRelative(-48f, 0f)
                curveToRelative(-13.3f, 0f, -24f, 10.7f, -24f, 24f)
                close()
                moveToRelative(92.5f, 141.4f)
                lineToRelative(33.9f, -33.9f)
                curveToRelative(9.4f, -9.4f, 9.4f, -24.6f, 0f, -33.9f)
                reflectiveCurveToRelative(-24.6f, -9.4f, -33.9f, 0f)
                lineTo(66.6f, 251.6f)
                curveToRelative(-9.4f, 9.4f, -9.4f, 24.6f, 0f, 33.9f)
                reflectiveCurveToRelative(24.6f, 9.4f, 33.9f, 0f)
                close()
                moveTo(66.6f, 2.7f)
                curveToRelative(-9.4f, 9.4f, -9.4f, 24.6f, 0f, 33.9f)
                lineToRelative(33.9f, 33.9f)
                curveToRelative(9.4f, 9.4f, 24.6f, 9.4f, 33.9f, 0f)
                reflectiveCurveToRelative(9.4f, -24.6f, 0f, -33.9f)
                lineTo(100.5f, 2.7f)
                curveTo(91.1f, -6.7f, 76f, -6.7f, 66.6f, 2.7f)
                close()
                moveTo(352f, 80f)
                arcToRelative(56f, 56f, 0f, true, false, 0f, -112f)
                arcToRelative(56f, 56f, 0f, true, false, 0f, 112f)
                close()
                moveTo(246.2f, 384f)
                lineToRelative(25.8f, 0f)
                lineToRelative(0f, 128f)
                curveToRelative(0f, 17.7f, 14.3f, 32f, 32f, 32f)
                reflectiveCurveToRelative(32f, -14.3f, 32f, -32f)
                lineToRelative(0f, -128f)
                lineToRelative(32f, 0f)
                lineToRelative(0f, 128f)
                curveToRelative(0f, 17.7f, 14.3f, 32f, 32f, 32f)
                reflectiveCurveToRelative(32f, -14.3f, 32f, -32f)
                lineToRelative(0f, -128f)
                lineToRelative(25.8f, 0f)
                curveToRelative(10.9f, 0f, 18.6f, -10.7f, 15.2f, -21.1f)
                lineToRelative(-43f, -129f)
                lineToRelative(48.3f, 65.1f)
                curveToRelative(10.5f, 14.2f, 30.6f, 17.2f, 44.8f, 6.6f)
                reflectiveCurveToRelative(17.2f, -30.6f, 6.6f, -44.8f)
                lineToRelative(-70.5f, -95f)
                curveTo(434f, 132f, 394.3f, 112f, 352f, 112f)
                reflectiveCurveToRelative(-82f, 20f, -107.2f, 53.9f)
                lineToRelative(-70.5f, 95f)
                curveToRelative(-10.5f, 14.2f, -7.6f, 34.2f, 6.6f, 44.8f)
                reflectiveCurveToRelative(34.2f, 7.6f, 44.8f, -6.6f)
                lineToRelative(48.3f, -65.1f)
                lineToRelative(-43f, 129f)
                curveToRelative(-3.5f, 10.4f, 4.3f, 21.1f, 15.2f, 21.1f)
                close()
            }
        }.build()
        return _PersonDressBurst!!
    }

@Suppress("ObjectPropertyName")
private var _PersonDressBurst: ImageVector? = null
