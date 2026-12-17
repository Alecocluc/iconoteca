package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Googleadmob: ImageVector
    get() {
        if (_Googleadmob != null) {
            return _Googleadmob!!
        }
        _Googleadmob = ImageVector.Builder(
            name = "Googleadmob",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.46f, 0.033f)
                horizontalLineToRelative(-0.052f)
                arcTo(11.993f, 11.993f, 0f, false, false, 0f, 11.922f)
                verticalLineToRelative(0.052f)
                curveToRelative(0f, 7.475f, 6.563f, 11.928f, 11.447f, 11.928f)
                horizontalLineToRelative(0.17f)
                arcToRelative(3.086f, 3.086f, 0f, false, false, 3.125f, -3.047f)
                curveToRelative(0f, -1.693f, -1.433f, -2.917f, -3.152f, -2.917f)
                horizontalLineToRelative(-0.039f)
                arcToRelative(6.016f, 6.016f, 0f, false, true, -5.508f, -6.368f)
                verticalLineToRelative(-0.052f)
                arcToRelative(6.016f, 6.016f, 0f, false, true, 5.573f, -5.509f)
                curveToRelative(1.719f, 0f, 3.125f, -1.237f, 3.125f, -2.917f)
                arcTo(3.086f, 3.086f, 0f, false, false, 11.604f, 0.02f)
                horizontalLineToRelative(-0.143f)
                close()
                moveToRelative(2.031f, 0.026f)
                arcToRelative(3.516f, 3.516f, 0f, false, true, 1.746f, 3.021f)
                arcToRelative(3.386f, 3.386f, 0f, false, true, -1.928f, 3.047f)
                curveToRelative(2.865f, 0.6f, 4.532f, 3.126f, 4.688f, 5.378f)
                verticalLineToRelative(7.684f)
                arcToRelative(3.49f, 3.49f, 0f, false, true, 6.003f, 0.026f)
                verticalLineToRelative(-7.736f)
                arcTo(12.046f, 12.046f, 0f, false, false, 13.491f, 0.045f)
                close()
                moveToRelative(7.475f, 17.932f)
                arcToRelative(2.995f, 2.995f, 0f, true, false, 0.04f, 0f)
                close()
            }
        }.build()
        return _Googleadmob!!
    }

@Suppress("ObjectPropertyName")
private var _Googleadmob: ImageVector? = null
