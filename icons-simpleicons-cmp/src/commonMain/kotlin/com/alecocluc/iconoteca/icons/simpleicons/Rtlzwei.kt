package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Rtlzwei: ImageVector
    get() {
        if (_Rtlzwei != null) {
            return _Rtlzwei!!
        }
        _Rtlzwei = ImageVector.Builder(
            name = "Rtlzwei",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 0f)
                verticalLineToRelative(24f)
                horizontalLineToRelative(7.38f)
                verticalLineToRelative(-3.69f)
                horizontalLineTo(3.692f)
                lineTo(3.69f, 3.69f)
                horizontalLineToRelative(9.229f)
                verticalLineTo(0f)
                horizontalLineTo(0f)
                close()
                moveToRelative(16.61f, 0f)
                verticalLineToRelative(3.69f)
                horizontalLineToRelative(3.7f)
                verticalLineToRelative(16.62f)
                horizontalLineToRelative(-9.238f)
                verticalLineTo(24f)
                horizontalLineTo(24f)
                verticalLineTo(0f)
                horizontalLineToRelative(-7.39f)
                close()
                moveToRelative(-0.003f, 6.49f)
                lineToRelative(-3.689f, 0.717f)
                verticalLineToRelative(9.227f)
                lineToRelative(3.69f, -0.715f)
                verticalLineTo(6.49f)
                close()
                moveToRelative(-5.535f, 1.076f)
                lineToRelative(-3.69f, 0.715f)
                verticalLineToRelative(9.229f)
                lineToRelative(3.69f, -0.717f)
                verticalLineTo(7.566f)
                close()
            }
        }.build()
        return _Rtlzwei!!
    }

@Suppress("ObjectPropertyName")
private var _Rtlzwei: ImageVector? = null
