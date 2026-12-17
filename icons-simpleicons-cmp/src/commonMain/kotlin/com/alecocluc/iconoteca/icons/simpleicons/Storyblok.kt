package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Storyblok: ImageVector
    get() {
        if (_Storyblok != null) {
            return _Storyblok!!
        }
        _Storyblok = ImageVector.Builder(
            name = "Storyblok",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.953f, 11.462f)
                horizontalLineTo(9.088f)
                verticalLineToRelative(2.34f)
                horizontalLineToRelative(4.748f)
                curveToRelative(0.281f, 0f, 0.538f, -0.118f, 0.749f, -0.305f)
                curveToRelative(0.187f, -0.187f, 0.304f, -0.468f, 0.304f, -0.819f)
                arcToRelative(1.404f, 1.404f, 0f, false, false, -0.257f, -0.842f)
                curveToRelative(-0.188f, -0.234f, -0.398f, -0.374f, -0.679f, -0.374f)
                close()
                moveToRelative(0.164f, -2.83f)
                curveToRelative(0.21f, -0.14f, 0.304f, -0.445f, 0.304f, -0.843f)
                curveToRelative(0f, -0.35f, -0.094f, -0.608f, -0.257f, -0.771f)
                arcToRelative(0.935f, 0.935f, 0f, false, false, -0.608f, -0.234f)
                horizontalLineTo(9.088f)
                verticalLineToRelative(2.105f)
                horizontalLineToRelative(4.374f)
                curveToRelative(0.234f, 0f, 0.468f, -0.117f, 0.655f, -0.257f)
                close()
                moveTo(21.251f, 0f)
                horizontalLineTo(2.89f)
                curveToRelative(-0.585f, 0f, -1.053f, 0.468f, -1.053f, 1.03f)
                verticalLineToRelative(18.385f)
                curveToRelative(0f, 0.562f, 0.468f, 0.912f, 1.03f, 0.912f)
                horizontalLineTo(5.58f)
                verticalLineTo(24f)
                lineToRelative(3.368f, -3.65f)
                horizontalLineToRelative(12.304f)
                curveToRelative(0.562f, 0f, 0.913f, -0.35f, 0.913f, -0.935f)
                verticalLineTo(1.053f)
                curveToRelative(0f, -0.562f, -0.351f, -1.03f, -0.936f, -1.03f)
                close()
                moveToRelative(-3.087f, 14.9f)
                arcToRelative(2.827f, 2.827f, 0f, false, true, -1.006f, 1.03f)
                curveToRelative(-0.445f, 0.28f, -0.936f, 0.538f, -1.497f, 0.655f)
                curveToRelative(-0.562f, 0.14f, -1.17f, 0.257f, -1.801f, 0.257f)
                horizontalLineTo(5.579f)
                verticalLineToRelative(-13.1f)
                horizontalLineToRelative(9.403f)
                curveToRelative(0.468f, 0f, 0.866f, 0.094f, 1.24f, 0.305f)
                curveToRelative(0.351f, 0.187f, 0.679f, 0.444f, 0.936f, 0.748f)
                curveToRelative(0.524f, 0.64f, 0.806f, 1.443f, 0.795f, 2.27f)
                curveToRelative(0f, 0.608f, -0.164f, 1.192f, -0.468f, 1.754f)
                arcToRelative(2.924f, 2.924f, 0f, false, true, -1.403f, 1.263f)
                curveToRelative(0.748f, 0.21f, 1.333f, 0.585f, 1.778f, 1.123f)
                curveToRelative(0.42f, 0.561f, 0.631f, 1.286f, 0.631f, 2.199f)
                curveToRelative(0f, 0.584f, -0.117f, 1.076f, -0.35f, 1.497f)
                close()
            }
        }.build()
        return _Storyblok!!
    }

@Suppress("ObjectPropertyName")
private var _Storyblok: ImageVector? = null
