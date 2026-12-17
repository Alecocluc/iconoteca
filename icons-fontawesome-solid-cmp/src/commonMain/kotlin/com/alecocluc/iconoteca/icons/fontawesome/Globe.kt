package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Globe: ImageVector
    get() {
        if (_Globe != null) {
            return _Globe!!
        }
        _Globe = ImageVector.Builder(
            name = "Globe",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(351.9f, 280f)
                lineToRelative(-190.9f, 0f)
                curveToRelative(2.9f, 64.5f, 17.2f, 123.9f, 37.5f, 167.4f)
                curveToRelative(11.4f, 24.5f, 23.7f, 41.8f, 35.1f, 52.4f)
                curveToRelative(11.2f, 10.5f, 18.9f, 12.2f, 22.9f, 12.2f)
                reflectiveCurveToRelative(11.7f, -1.7f, 22.9f, -12.2f)
                curveToRelative(11.4f, -10.6f, 23.7f, -28f, 35.1f, -52.4f)
                curveToRelative(20.3f, -43.5f, 34.6f, -102.9f, 37.5f, -167.4f)
                close()
                moveTo(160.9f, 232f)
                lineToRelative(190.9f, 0f)
                curveTo(349f, 167.5f, 334.7f, 108.1f, 314.4f, 64.6f)
                curveTo(303f, 40.2f, 290.7f, 22.8f, 279.3f, 12.2f)
                curveTo(268.1f, 1.7f, 260.4f, 0f, 256.4f, 0f)
                reflectiveCurveToRelative(-11.7f, 1.7f, -22.9f, 12.2f)
                curveToRelative(-11.4f, 10.6f, -23.7f, 28f, -35.1f, 52.4f)
                curveToRelative(-20.3f, 43.5f, -34.6f, 102.9f, -37.5f, 167.4f)
                close()
                moveToRelative(-48f, 0f)
                curveTo(116.4f, 146.4f, 138.5f, 66.9f, 170.8f, 14.7f)
                curveTo(78.7f, 47.3f, 10.9f, 131.2f, 1.5f, 232f)
                lineToRelative(111.4f, 0f)
                close()
                moveTo(1.5f, 280f)
                curveToRelative(9.4f, 100.8f, 77.2f, 184.7f, 169.3f, 217.3f)
                curveToRelative(-32.3f, -52.2f, -54.4f, -131.7f, -57.9f, -217.3f)
                lineTo(1.5f, 280f)
                close()
                moveToRelative(398.4f, 0f)
                curveToRelative(-3.5f, 85.6f, -25.6f, 165.1f, -57.9f, 217.3f)
                curveToRelative(92.1f, -32.7f, 159.9f, -116.5f, 169.3f, -217.3f)
                lineToRelative(-111.4f, 0f)
                close()
                moveToRelative(111.4f, -48f)
                curveTo(501.9f, 131.2f, 434.1f, 47.3f, 342f, 14.7f)
                curveTo(374.3f, 66.9f, 396.4f, 146.4f, 399.9f, 232f)
                lineToRelative(111.4f, 0f)
                close()
            }
        }.build()
        return _Globe!!
    }

@Suppress("ObjectPropertyName")
private var _Globe: ImageVector? = null
