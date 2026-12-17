package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Supabase: ImageVector
    get() {
        if (_Supabase != null) {
            return _Supabase!!
        }
        _Supabase = ImageVector.Builder(
            name = "Supabase",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.9f, 1.036f)
                curveToRelative(-0.015f, -0.986f, -1.26f, -1.41f, -1.874f, -0.637f)
                lineTo(0.764f, 12.05f)
                curveTo(-0.33f, 13.427f, 0.65f, 15.455f, 2.409f, 15.455f)
                horizontalLineToRelative(9.579f)
                lineToRelative(0.113f, 7.51f)
                curveToRelative(0.014f, 0.985f, 1.259f, 1.408f, 1.873f, 0.636f)
                lineToRelative(9.262f, -11.653f)
                curveToRelative(1.093f, -1.375f, 0.113f, -3.403f, -1.645f, -3.403f)
                horizontalLineToRelative(-9.642f)
                close()
            }
        }.build()
        return _Supabase!!
    }

@Suppress("ObjectPropertyName")
private var _Supabase: ImageVector? = null
