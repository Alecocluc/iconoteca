package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.SwitchAccount: ImageVector
    get() {
        if (_SwitchAccount != null) {
            return _SwitchAccount!!
        }
        _SwitchAccount = ImageVector.Builder(
            name = "SwitchAccount",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 6f)
                horizontalLineTo(2f)
                verticalLineToRelative(16f)
                horizontalLineToRelative(16f)
                verticalLineToRelative(-2f)
                horizontalLineTo(4f)
                verticalLineTo(6f)
                close()
                moveToRelative(2f, -4f)
                verticalLineToRelative(16f)
                horizontalLineToRelative(16f)
                verticalLineTo(2f)
                horizontalLineTo(6f)
                close()
                moveToRelative(8f, 3f)
                curveToRelative(1.66f, 0f, 3f, 1.34f, 3f, 3f)
                reflectiveCurveToRelative(-1.34f, 3f, -3f, 3f)
                reflectiveCurveToRelative(-3f, -1.34f, -3f, -3f)
                reflectiveCurveToRelative(1.34f, -3f, 3f, -3f)
                close()
                moveTo(7.76f, 16f)
                curveToRelative(1.47f, -1.83f, 3.71f, -3f, 6.24f, -3f)
                reflectiveCurveToRelative(4.77f, 1.17f, 6.24f, 3f)
                horizontalLineTo(7.76f)
                close()
            }
        }.build()
        return _SwitchAccount!!
    }

@Suppress("ObjectPropertyName")
private var _SwitchAccount: ImageVector? = null
