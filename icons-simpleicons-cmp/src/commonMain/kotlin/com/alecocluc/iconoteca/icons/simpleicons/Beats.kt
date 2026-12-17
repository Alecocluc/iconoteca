package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Beats: ImageVector
    get() {
        if (_Beats != null) {
            return _Beats!!
        }
        _Beats = ImageVector.Builder(
            name = "Beats",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.625f, 0f)
                verticalLineToRelative(15f)
                horizontalLineToRelative(8.25f)
                arcToRelative(7.5f, 7.5f, 0f, false, false, 0f, -15f)
                close()
                moveToRelative(17.016f, 11.705f)
                curveToRelative(-1.571f, 3.261f, -4.91f, 5.517f, -8.766f, 5.517f)
                horizontalLineToRelative(-8.25f)
                verticalLineTo(24f)
                horizontalLineToRelative(11.25f)
                arcToRelative(7.5f, 7.5f, 0f, false, false, 5.766f, -12.295f)
                close()
            }
        }.build()
        return _Beats!!
    }

@Suppress("ObjectPropertyName")
private var _Beats: ImageVector? = null
