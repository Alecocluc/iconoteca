package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Hedera: ImageVector
    get() {
        if (_Hedera != null) {
            return _Hedera!!
        }
        _Hedera = ImageVector.Builder(
            name = "Hedera",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 0f)
                arcToRelative(12f, 12f, 0f, true, false, 0f, 24f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                close()
                moveToRelative(4.9571f, 17.3963f)
                horizontalLineToRelative(-1.5812f)
                verticalLineTo(14.01f)
                horizontalLineTo(8.6224f)
                verticalLineToRelative(3.3777f)
                horizontalLineTo(7.0498f)
                verticalLineTo(6.6037f)
                horizontalLineTo(8.631f)
                verticalLineToRelative(3.3845f)
                horizontalLineToRelative(6.7535f)
                verticalLineTo(6.6037f)
                horizontalLineToRelative(1.5812f)
                close()
                moveToRelative(-1.5812f, -6.2592f)
                horizontalLineTo(8.6224f)
                verticalLineToRelative(1.7241f)
                horizontalLineToRelative(6.7535f)
                close()
            }
        }.build()
        return _Hedera!!
    }

@Suppress("ObjectPropertyName")
private var _Hedera: ImageVector? = null
