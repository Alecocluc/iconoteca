package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Namesilo: ImageVector
    get() {
        if (_Namesilo != null) {
            return _Namesilo!!
        }
        _Namesilo = ImageVector.Builder(
            name = "Namesilo",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.65f, 0f)
                arcTo(4.65f, 4.65f, 0f, false, false, 0f, 4.65f)
                verticalLineToRelative(14.7f)
                arcTo(4.65f, 4.65f, 0f, false, false, 4.65f, 24f)
                horizontalLineToRelative(14.7f)
                arcTo(4.65f, 4.65f, 0f, false, false, 24f, 19.35f)
                verticalLineTo(4.65f)
                arcTo(4.65f, 4.65f, 0f, false, false, 19.35f, 0f)
                close()
                moveToRelative(7.21f, 4.2f)
                lineToRelative(4.64f, 3.048f)
                verticalLineTo(8.86f)
                horizontalLineToRelative(-0.006f)
                curveToRelative(-0.124f, 0.4f, -2.156f, 0.718f, -4.644f, 0.718f)
                reflectiveCurveTo(7.33f, 9.26f, 7.206f, 8.86f)
                horizontalLineTo(7.2f)
                verticalLineTo(7.248f)
                close()
                moveTo(7.2f, 9.384f)
                curveToRelative(0f, 0.5f, 2.082f, 0.906f, 4.65f, 0.906f)
                curveToRelative(2.568f, 0f, 4.65f, -0.406f, 4.65f, -0.906f)
                verticalLineToRelative(2.587f)
                curveToRelative(0f, 0.5f, -2.082f, 0.905f, -4.65f, 0.905f)
                curveToRelative(-2.568f, 0f, -4.65f, -0.405f, -4.65f, -0.905f)
                close()
                moveToRelative(0f, 3.3f)
                curveToRelative(0f, 0.5f, 2.082f, 0.906f, 4.65f, 0.906f)
                curveToRelative(2.568f, 0f, 4.65f, -0.405f, 4.65f, -0.905f)
                verticalLineToRelative(2.586f)
                curveToRelative(0f, 0.5f, -2.082f, 0.906f, -4.65f, 0.906f)
                curveToRelative(-2.568f, 0f, -4.65f, -0.406f, -4.65f, -0.906f)
                close()
                moveToRelative(0f, 3.301f)
                curveToRelative(0f, 0.5f, 2.082f, 0.906f, 4.65f, 0.906f)
                curveToRelative(2.568f, 0f, 4.65f, -0.406f, 4.65f, -0.906f)
                verticalLineToRelative(2.587f)
                curveToRelative(0f, 0.5f, -2.082f, 0.906f, -4.65f, 0.906f)
                curveToRelative(-2.568f, 0f, -4.65f, -0.406f, -4.65f, -0.906f)
                close()
            }
        }.build()
        return _Namesilo!!
    }

@Suppress("ObjectPropertyName")
private var _Namesilo: ImageVector? = null
