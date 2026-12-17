package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Badoo: ImageVector
    get() {
        if (_Badoo != null) {
            return _Badoo!!
        }
        _Badoo = ImageVector.Builder(
            name = "Badoo",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.68f, 2.809f)
                curveToRelative(3.392f, 0f, 6.32f, 2.788f, 6.32f, 6.228f)
                curveToRelative(0f, 6.71f, -6.6f, 12.158f, -12f, 12.158f)
                reflectiveCurveTo(0f, 15.748f, 0f, 9.037f)
                curveToRelative(0f, -3.44f, 2.928f, -6.228f, 6.32f, -6.228f)
                curveToRelative(4.128f, 0f, 5.578f, 3.179f, 5.68f, 3.411f)
                arcToRelative(6.079f, 6.079f, 0f, false, true, 5.67f, -3.411f)
                close()
                moveToRelative(1.078f, 6.488f)
                verticalLineTo(9.11f)
                horizontalLineToRelative(-2.38f)
                verticalLineToRelative(0.186f)
                curveToRelative(0f, 2.352f, -1.97f, 4.276f, -4.378f, 4.276f)
                curveToRelative(-2.417f, 0f, -4.369f, -1.924f, -4.369f, -4.276f)
                verticalLineTo(9.11f)
                horizontalLineTo(5.233f)
                verticalLineToRelative(0.186f)
                curveToRelative(0f, 1.766f, 0.697f, 3.42f, 1.98f, 4.666f)
                arcToRelative(6.795f, 6.795f, 0f, false, false, 4.778f, 1.933f)
                arcToRelative(6.797f, 6.797f, 0f, false, false, 4.777f, -1.933f)
                arcToRelative(6.488f, 6.488f, 0f, false, false, 1.98f, -4.666f)
                close()
            }
        }.build()
        return _Badoo!!
    }

@Suppress("ObjectPropertyName")
private var _Badoo: ImageVector? = null
