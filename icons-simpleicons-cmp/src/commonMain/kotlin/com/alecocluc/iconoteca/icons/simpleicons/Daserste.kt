package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Daserste: ImageVector
    get() {
        if (_Daserste != null) {
            return _Daserste!!
        }
        _Daserste = ImageVector.Builder(
            name = "Daserste",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.646f, 0.005f)
                curveTo(5.158f, 0.2f, -0.001f, 5.57f, 0f, 12.127f)
                curveTo(0.135f, 18.724f, 5.468f, 24f, 12f, 24f)
                reflectiveCurveToRelative(11.865f, -5.276f, 12f, -11.873f)
                curveTo(24.001f, 5.291f, 18.41f, -0.195f, 11.645f, 0.005f)
                close()
                moveToRelative(5.138f, 4.93f)
                verticalLineTo(16.96f)
                lineTo(8.78f, 19.92f)
                verticalLineToRelative(-9.08f)
                lineToRelative(-3.9f, 1.386f)
                verticalLineTo(9.263f)
                lineToRelative(11.903f, -4.328f)
                close()
            }
        }.build()
        return _Daserste!!
    }

@Suppress("ObjectPropertyName")
private var _Daserste: ImageVector? = null
