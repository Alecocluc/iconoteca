package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Fig: ImageVector
    get() {
        if (_Fig != null) {
            return _Fig!!
        }
        _Fig = ImageVector.Builder(
            name = "Fig",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.543f, 0f)
                arcTo(4.543f, 4.543f, 0f, false, false, 0f, 4.543f)
                verticalLineToRelative(14.914f)
                arcTo(4.543f, 4.543f, 0f, false, false, 4.543f, 24f)
                horizontalLineToRelative(14.914f)
                arcTo(4.543f, 4.543f, 0f, false, false, 24f, 19.457f)
                verticalLineTo(4.543f)
                arcTo(4.543f, 4.543f, 0f, false, false, 19.457f, 0f)
                horizontalLineTo(4.543f)
                close()
                moveToRelative(10.715f, 2.572f)
                horizontalLineToRelative(3.086f)
                arcToRelative(3.326f, 3.326f, 0f, false, true, 0.656f, 0.065f)
                arcToRelative(3.28f, 3.28f, 0f, false, true, 0.898f, 0.326f)
                curveToRelative(0.093f, 0.05f, 0.181f, 0.106f, 0.268f, 0.164f)
                curveToRelative(0.087f, 0.058f, 0.172f, 0.12f, 0.252f, 0.186f)
                arcToRelative(3.264f, 3.264f, 0f, false, true, 0.789f, 0.96f)
                curveToRelative(0.05f, 0.093f, 0.098f, 0.188f, 0.139f, 0.286f)
                arcToRelative(3.21f, 3.21f, 0f, false, true, 0.187f, 0.61f)
                arcToRelative(3.276f, 3.276f, 0f, false, true, 0.067f, 0.66f)
                verticalLineToRelative(12.343f)
                arcToRelative(3.276f, 3.276f, 0f, false, true, -0.146f, 0.97f)
                arcToRelative(3.21f, 3.21f, 0f, false, true, -0.108f, 0.3f)
                arcToRelative(3.259f, 3.259f, 0f, false, true, -0.301f, 0.552f)
                arcToRelative(3.28f, 3.28f, 0f, false, true, -0.627f, 0.694f)
                curveToRelative(-0.08f, 0.066f, -0.165f, 0.127f, -0.252f, 0.185f)
                arcToRelative(3.242f, 3.242f, 0f, false, true, -0.553f, 0.3f)
                arcToRelative(3.222f, 3.222f, 0f, false, true, -1.27f, 0.255f)
                horizontalLineToRelative(-3.085f)
                arcToRelative(3.326f, 3.326f, 0f, false, true, -0.658f, -0.065f)
                arcToRelative(3.242f, 3.242f, 0f, false, true, -2.344f, -1.922f)
                arcToRelative(3.222f, 3.222f, 0f, false, true, -0.256f, -1.27f)
                verticalLineTo(5.829f)
                arcToRelative(3.324f, 3.324f, 0f, false, true, 0.393f, -1.555f)
                arcToRelative(3.221f, 3.221f, 0f, false, true, 1.04f, -1.146f)
                arcToRelative(3.241f, 3.241f, 0f, false, true, 0.553f, -0.3f)
                arcToRelative(3.26f, 3.26f, 0f, false, true, 1.272f, -0.255f)
                close()
            }
        }.build()
        return _Fig!!
    }

@Suppress("ObjectPropertyName")
private var _Fig: ImageVector? = null
