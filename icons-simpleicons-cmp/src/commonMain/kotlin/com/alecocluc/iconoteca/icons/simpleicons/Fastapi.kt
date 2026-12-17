package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Fastapi: ImageVector
    get() {
        if (_Fastapi != null) {
            return _Fastapi!!
        }
        _Fastapi = ImageVector.Builder(
            name = "Fastapi",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 0.0387f)
                curveTo(5.3729f, 0.0384f, 0.0003f, 5.3931f, 0f, 11.9988f)
                curveToRelative(-0.001f, 6.6066f, 5.372f, 11.9628f, 12f, 11.9625f)
                curveToRelative(6.628f, 0.0003f, 12.001f, -5.3559f, 12f, -11.9625f)
                curveToRelative(-0.0003f, -6.6057f, -5.3729f, -11.9604f, -12f, -11.96f)
                moveToRelative(-0.829f, 5.4153f)
                horizontalLineToRelative(7.55f)
                lineToRelative(-7.5805f, 5.3284f)
                horizontalLineToRelative(5.1828f)
                lineTo(5.279f, 18.5436f)
                quadToRelative(2.9466f, -6.5444f, 5.892f, -13.0896f)
            }
        }.build()
        return _Fastapi!!
    }

@Suppress("ObjectPropertyName")
private var _Fastapi: ImageVector? = null
