package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Regular.Gem: ImageVector
    get() {
        if (_Gem != null) {
            return _Gem!!
        }
        _Gem = ImageVector.Builder(
            name = "Gem",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(168.5f, 72f)
                lineToRelative(87.5f, 93f)
                lineToRelative(87.5f, -93f)
                lineToRelative(-175f, 0f)
                close()
                moveTo(383.9f, 99.1f)
                lineToRelative(-72.3f, 76.9f)
                lineToRelative(129f, 0f)
                lineToRelative(-56.6f, -76.9f)
                close()
                moveToRelative(50f, 124.9f)
                lineTo(78.1f, 224f)
                lineTo(256f, 420.3f)
                lineTo(433.9f, 224f)
                close()
                moveTo(71.5f, 176f)
                lineToRelative(129f, 0f)
                lineToRelative(-72.3f, -76.9f)
                lineToRelative(-56.6f, 76.9f)
                close()
                moveToRelative(434.3f, 40.1f)
                lineToRelative(-232f, 256f)
                curveToRelative(-4.5f, 5f, -11f, 7.9f, -17.8f, 7.9f)
                reflectiveCurveToRelative(-13.2f, -2.9f, -17.8f, -7.9f)
                lineToRelative(-232f, -256f)
                curveToRelative(-7.7f, -8.5f, -8.3f, -21.2f, -1.5f, -30.4f)
                lineToRelative(112f, -152f)
                curveToRelative(4.5f, -6.1f, 11.7f, -9.8f, 19.3f, -9.8f)
                lineToRelative(240f, 0f)
                curveToRelative(7.6f, 0f, 14.8f, 3.6f, 19.3f, 9.8f)
                lineToRelative(112f, 152f)
                curveToRelative(6.8f, 9.2f, 6.1f, 21.9f, -1.5f, 30.4f)
                close()
            }
        }.build()
        return _Gem!!
    }

@Suppress("ObjectPropertyName")
private var _Gem: ImageVector? = null
