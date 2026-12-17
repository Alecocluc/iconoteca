package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Radixui: ImageVector
    get() {
        if (_Radixui != null) {
            return _Radixui!!
        }
        _Radixui = ImageVector.Builder(
            name = "Radixui",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.52f, 24f)
                arcToRelative(7.68f, 7.68f, 0f, false, true, -7.68f, -7.68f)
                arcToRelative(7.68f, 7.68f, 0f, false, true, 7.68f, -7.68f)
                verticalLineTo(24f)
                close()
                moveToRelative(0f, -24f)
                verticalLineToRelative(7.68f)
                horizontalLineTo(3.84f)
                verticalLineTo(0f)
                horizontalLineToRelative(7.68f)
                close()
                moveToRelative(4.8f, 7.68f)
                arcToRelative(3.84f, 3.84f, 0f, true, true, 0f, -7.68f)
                arcToRelative(3.84f, 3.84f, 0f, false, true, 0f, 7.68f)
                close()
            }
        }.build()
        return _Radixui!!
    }

@Suppress("ObjectPropertyName")
private var _Radixui: ImageVector? = null
