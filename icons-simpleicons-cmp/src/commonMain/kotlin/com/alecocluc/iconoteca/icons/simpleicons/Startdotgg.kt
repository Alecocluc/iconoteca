package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Startdotgg: ImageVector
    get() {
        if (_Startdotgg != null) {
            return _Startdotgg!!
        }
        _Startdotgg = ImageVector.Builder(
            name = "Startdotgg",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 0f)
                arcTo(5.999f, 5.999f, 0f, false, false, 0.002f, 6f)
                verticalLineToRelative(5.252f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.75f, 0.748f)
                horizontalLineTo(5.25f)
                arcToRelative(0.748f, 0.748f, 0f, false, false, 0.75f, -0.747f)
                verticalLineTo(6.749f)
                curveTo(6f, 6.334f, 6.336f, 6f, 6.748f, 6f)
                horizontalLineToRelative(16.497f)
                arcToRelative(0.748f, 0.748f, 0f, false, false, 0.749f, -0.748f)
                verticalLineTo(0.749f)
                arcTo(0.743f, 0.743f, 0f, false, false, 23.247f, 0f)
                close()
                moveToRelative(12.75f, 12f)
                arcToRelative(0.748f, 0.748f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(4.5f)
                arcToRelative(0.748f, 0.748f, 0f, false, true, -0.747f, 0.748f)
                horizontalLineTo(0.753f)
                arcToRelative(0.754f, 0.754f, 0f, false, false, -0.75f, 0.751f)
                verticalLineToRelative(4.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.75f, 0.751f)
                horizontalLineTo(18f)
                arcToRelative(5.999f, 5.999f, 0f, false, false, 5.999f, -6f)
                verticalLineToRelative(-5.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                close()
            }
        }.build()
        return _Startdotgg!!
    }

@Suppress("ObjectPropertyName")
private var _Startdotgg: ImageVector? = null
