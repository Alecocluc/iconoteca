package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Autocad: ImageVector
    get() {
        if (_Autocad != null) {
            return _Autocad!!
        }
        _Autocad = ImageVector.Builder(
            name = "Autocad",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.8672f, 1.0527f)
                verticalLineToRelative(0.0157f)
                lineTo(0f, 3.3848f)
                verticalLineToRelative(17.914f)
                lineToRelative(3.8965f, -2.332f)
                horizontalLineToRelative(18.3398f)
                verticalLineTo(2.3301f)
                curveToRelative(0f, -0.702f, -0.5773f, -1.2774f, -1.2793f, -1.2774f)
                horizontalLineTo(3.8672f)
                close()
                moveToRelative(7.5058f, 4.0098f)
                horizontalLineToRelative(3.3008f)
                lineToRelative(2.9844f, 9.9512f)
                horizontalLineToRelative(-2.5879f)
                lineToRelative(-0.5683f, -2.1895f)
                horizontalLineToRelative(-2.9844f)
                lineToRelative(-0.5703f, 2.1621f)
                horizontalLineToRelative(-2.416f)
                lineToRelative(2.8417f, -9.9238f)
                close()
                moveToRelative(11.8633f, 0.0273f)
                verticalLineToRelative(14.877f)
                horizontalLineTo(4.172f)
                lineToRelative(-2.0684f, 1.2383f)
                verticalLineToRelative(0.4648f)
                curveToRelative(0f, 0.702f, 0.5793f, 1.2774f, 1.2813f, 1.2774f)
                horizontalLineTo(24f)
                verticalLineTo(5.0898f)
                horizontalLineToRelative(-0.7637f)
                close()
                moveTo(12.9668f, 6.6816f)
                lineToRelative(-0.9941f, 4.3243f)
                horizontalLineToRelative(2.0468f)
                lineToRelative(-1.0527f, -4.3243f)
                close()
            }
        }.build()
        return _Autocad!!
    }

@Suppress("ObjectPropertyName")
private var _Autocad: ImageVector? = null
