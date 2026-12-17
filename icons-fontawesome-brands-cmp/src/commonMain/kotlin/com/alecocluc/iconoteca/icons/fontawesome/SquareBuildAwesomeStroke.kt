package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.SquareBuildAwesomeStroke: ImageVector
    get() {
        if (_SquareBuildAwesomeStroke != null) {
            return _SquareBuildAwesomeStroke!!
        }
        _SquareBuildAwesomeStroke = ImageVector.Builder(
            name = "SquareBuildAwesomeStroke",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(384f, 32f)
                curveToRelative(35.3f, 0f, 64f, 28.7f, 64f, 64f)
                lineToRelative(0f, 320f)
                curveToRelative(0f, 35.3f, -28.7f, 64f, -64f, 64f)
                lineTo(64f, 480f)
                curveToRelative(-35.3f, 0f, -64f, -28.7f, -64f, -64f)
                lineTo(0f, 96f)
                curveTo(0f, 60.7f, 28.7f, 32f, 64f, 32f)
                lineToRelative(320f, 0f)
                close()
                moveTo(64f, 64f)
                curveTo(46.3f, 64f, 32f, 78.3f, 32f, 96f)
                lineToRelative(0f, 320f)
                curveToRelative(0f, 17.7f, 14.3f, 32f, 32f, 32f)
                lineToRelative(320f, 0f)
                curveToRelative(17.7f, 0f, 32f, -14.3f, 32f, -32f)
                lineToRelative(0f, -320f)
                curveToRelative(0f, -17.7f, -14.3f, -32f, -32f, -32f)
                lineTo(64f, 64f)
                close()
                moveToRelative(160f, 64f)
                curveToRelative(57.4f, 0f, 104f, 46.6f, 104f, 104f)
                curveToRelative(0f, 47.1f, -36.7f, 97.6f, -77.2f, 114.3f)
                lineToRelative(12.1f, 27.2f)
                curveToRelative(0.8f, 1.7f, 1.1f, 3.5f, 1.1f, 5.4f)
                curveToRelative(0f, 7.3f, -5.9f, 13.2f, -13.2f, 13.2f)
                lineToRelative(-53.6f, 0f)
                curveToRelative(-7.3f, 0f, -13.2f, -5.9f, -13.2f, -13.2f)
                curveToRelative(0f, -1.8f, 0.4f, -3.7f, 1.1f, -5.4f)
                lineToRelative(12.1f, -27.2f)
                curveToRelative(-40.5f, -16.7f, -77.2f, -67.2f, -77.2f, -114.3f)
                curveToRelative(0f, -57.4f, 46.6f, -104f, 104f, -104f)
                close()
                moveToRelative(-14.5f, 33.5f)
                curveToRelative(-31.3f, 6.4f, -55.2f, 33.1f, -57.4f, 65.8f)
                curveToRelative(-0.4f, 6.6f, 4.6f, 12.3f, 11.2f, 12.8f)
                reflectiveCurveToRelative(12.3f, -4.6f, 12.8f, -11.2f)
                curveToRelative(1.4f, -21.7f, 17.4f, -39.6f, 38.2f, -43.8f)
                curveToRelative(6.5f, -1.3f, 10.7f, -7.7f, 9.3f, -14.2f)
                reflectiveCurveToRelative(-7.7f, -10.7f, -14.2f, -9.3f)
                close()
            }
        }.build()
        return _SquareBuildAwesomeStroke!!
    }

@Suppress("ObjectPropertyName")
private var _SquareBuildAwesomeStroke: ImageVector? = null
