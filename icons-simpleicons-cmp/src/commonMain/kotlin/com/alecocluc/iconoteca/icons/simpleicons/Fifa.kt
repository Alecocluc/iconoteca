package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Fifa: ImageVector
    get() {
        if (_Fifa != null) {
            return _Fifa!!
        }
        _Fifa = ImageVector.Builder(
            name = "Fifa",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 8.064f)
                verticalLineToRelative(7.872f)
                horizontalLineToRelative(2.486f)
                verticalLineToRelative(-2.843f)
                horizontalLineToRelative(1.728f)
                lineToRelative(0.671f, -1.72f)
                horizontalLineTo(2.486f)
                verticalLineTo(9.775f)
                horizontalLineToRelative(2.92f)
                lineToRelative(0.637f, -1.711f)
                close()
                moveToRelative(6.804f, 0f)
                lineTo(6.8f, 15.936f)
                horizontalLineToRelative(2.457f)
                verticalLineTo(8.064f)
                close()
                moveToRelative(4.15f, 0f)
                verticalLineToRelative(7.872f)
                horizontalLineToRelative(2.484f)
                verticalLineToRelative(-2.843f)
                horizontalLineToRelative(1.726f)
                lineToRelative(0.677f, -1.72f)
                horizontalLineToRelative(-2.403f)
                verticalLineTo(9.775f)
                horizontalLineToRelative(2.922f)
                lineTo(17f, 8.064f)
                close()
                moveToRelative(7.658f, 0f)
                lineToRelative(-2.83f, 7.872f)
                horizontalLineToRelative(2.375f)
                lineToRelative(0.306f, -1.058f)
                horizontalLineToRelative(2.769f)
                lineToRelative(0.32f, 1.058f)
                horizontalLineTo(24f)
                lineToRelative(-2.837f, -7.872f)
                close()
                moveToRelative(1.235f, 2.023f)
                lineToRelative(0.981f, 3.277f)
                horizontalLineToRelative(-1.927f)
                close()
            }
        }.build()
        return _Fifa!!
    }

@Suppress("ObjectPropertyName")
private var _Fifa: ImageVector? = null
