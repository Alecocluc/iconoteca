package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Deepcool: ImageVector
    get() {
        if (_Deepcool != null) {
            return _Deepcool!!
        }
        _Deepcool = ImageVector.Builder(
            name = "Deepcool",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 12f)
                verticalLineToRelative(3.046f)
                horizontalLineTo(3.046f)
                verticalLineTo(6f)
                horizontalLineToRelative(6f)
                verticalLineTo(0f)
                horizontalLineTo(12f)
                verticalLineToRelative(9.046f)
                horizontalLineTo(6.092f)
                verticalLineTo(12f)
                horizontalLineTo(12f)
                close()
                moveToRelative(8.954f, 3.046f)
                verticalLineTo(18f)
                horizontalLineToRelative(-5.908f)
                verticalLineToRelative(6f)
                horizontalLineTo(12f)
                verticalLineToRelative(-8.954f)
                horizontalLineToRelative(8.954f)
                close()
            }
        }.build()
        return _Deepcool!!
    }

@Suppress("ObjectPropertyName")
private var _Deepcool: ImageVector? = null
