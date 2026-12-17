package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Disqus: ImageVector
    get() {
        if (_Disqus != null) {
            return _Disqus!!
        }
        _Disqus = ImageVector.Builder(
            name = "Disqus",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.438f, 23.654f)
                curveToRelative(-2.853f, 0f, -5.46f, -1.04f, -7.476f, -2.766f)
                lineTo(0f, 21.568f)
                lineToRelative(1.917f, -4.733f)
                curveTo(1.25f, 15.36f, 0.875f, 13.725f, 0.875f, 12f)
                curveTo(0.875f, 5.564f, 6.05f, 0.346f, 12.44f, 0.346f)
                curveTo(18.82f, 0.346f, 24f, 5.564f, 24f, 12f)
                curveToRelative(0f, 6.438f, -5.176f, 11.654f, -11.562f, 11.654f)
                close()
                moveToRelative(6.315f, -11.687f)
                verticalLineToRelative(-0.033f)
                curveToRelative(0f, -3.363f, -2.373f, -5.76f, -6.462f, -5.76f)
                horizontalLineTo(7.877f)
                verticalLineTo(17.83f)
                horizontalLineToRelative(4.35f)
                curveToRelative(4.12f, 0f, 6.525f, -2.5f, 6.525f, -5.863f)
                horizontalLineToRelative(0.004f)
                close()
                moveToRelative(-6.415f, 2.998f)
                horizontalLineToRelative(-1.29f)
                verticalLineTo(9.04f)
                horizontalLineToRelative(1.29f)
                curveToRelative(1.897f, 0f, 3.157f, 1.08f, 3.157f, 2.945f)
                verticalLineToRelative(0.03f)
                curveToRelative(0f, 1.884f, -1.26f, 2.95f, -3.157f, 2.95f)
                close()
            }
        }.build()
        return _Disqus!!
    }

@Suppress("ObjectPropertyName")
private var _Disqus: ImageVector? = null
