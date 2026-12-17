package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.RememberMe: ImageVector
    get() {
        if (_RememberMe != null) {
            return _RememberMe!!
        }
        _RememberMe = ImageVector.Builder(
            name = "RememberMe",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19f, 1f)
                horizontalLineTo(5f)
                verticalLineToRelative(22f)
                horizontalLineToRelative(14f)
                verticalLineTo(1f)
                close()
                moveToRelative(-2f, 14.21f)
                curveToRelative(-1.5f, -0.77f, -3.2f, -1.21f, -5f, -1.21f)
                reflectiveCurveToRelative(-3.5f, 0.44f, -5f, 1.21f)
                verticalLineTo(6f)
                horizontalLineToRelative(10f)
                verticalLineToRelative(9.21f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9f, 10f)
                arcToRelative(3f, 3f, 0f, true, false, 6f, 0f)
                arcToRelative(3f, 3f, 0f, true, false, -6f, 0f)
                close()
            }
        }.build()
        return _RememberMe!!
    }

@Suppress("ObjectPropertyName")
private var _RememberMe: ImageVector? = null
