package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Chase: ImageVector
    get() {
        if (_Chase != null) {
            return _Chase!!
        }
        _Chase = ImageVector.Builder(
            name = "Chase",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 15.415f)
                curveToRelative(0f, 0.468f, 0.38f, 0.85f, 0.848f, 0.85f)
                horizontalLineToRelative(5.937f)
                verticalLineTo(0.575f)
                lineTo(0f, 7.72f)
                verticalLineToRelative(7.695f)
                moveToRelative(15.416f, 8.582f)
                curveToRelative(0.467f, 0f, 0.846f, -0.38f, 0.846f, -0.849f)
                verticalLineToRelative(-5.937f)
                horizontalLineTo(0.573f)
                lineToRelative(7.146f, 6.785f)
                horizontalLineToRelative(7.697f)
                moveTo(24f, 8.587f)
                arcToRelative(0.844f, 0.844f, 0f, false, false, -0.847f, -0.846f)
                horizontalLineToRelative(-5.938f)
                verticalLineTo(23.43f)
                lineToRelative(6.782f, -7.148f)
                lineTo(24f, 8.586f)
                moveTo(8.585f, 0.003f)
                arcToRelative(0.847f, 0.847f, 0f, false, false, -0.847f, 0.847f)
                verticalLineToRelative(5.94f)
                horizontalLineToRelative(15.688f)
                lineTo(16.282f, 0.003f)
                horizontalLineTo(8.585f)
                close()
            }
        }.build()
        return _Chase!!
    }

@Suppress("ObjectPropertyName")
private var _Chase: ImageVector? = null
