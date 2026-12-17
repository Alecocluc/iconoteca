package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Wantedly: ImageVector
    get() {
        if (_Wantedly != null) {
            return _Wantedly!!
        }
        _Wantedly = ImageVector.Builder(
            name = "Wantedly",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18.453f, 14.555f)
                curveToRelative(-0.171f, -0.111f, -0.658f, -0.764f, -2.006f, -3.982f)
                arcToRelative(9.192f, 9.192f, 0f, false, false, -0.237f, -0.526f)
                lineToRelative(-0.274f, -0.664f)
                lineToRelative(-2.362f, -5.702f)
                horizontalLineTo(8.85f)
                lineToRelative(2.362f, 5.702f)
                lineToRelative(2.362f, 5.706f)
                lineToRelative(2.181f, 5.267f)
                arcToRelative(0.196f, 0.196f, 0f, false, false, 0.362f, 0f)
                lineToRelative(2.373f, -5.682f)
                arcToRelative(0.1f, 0.1f, 0f, false, false, -0.037f, -0.119f)
                close()
                moveToRelative(-8.85f, 0f)
                curveToRelative(-0.171f, -0.111f, -0.658f, -0.764f, -2.006f, -3.982f)
                arcToRelative(8.971f, 8.971f, 0f, false, false, -0.236f, -0.525f)
                lineToRelative(-0.276f, -0.665f)
                lineToRelative(-2.36f, -5.702f)
                horizontalLineTo(0f)
                lineToRelative(2.362f, 5.702f)
                lineToRelative(2.362f, 5.706f)
                lineToRelative(2.181f, 5.267f)
                arcToRelative(0.196f, 0.196f, 0f, false, false, 0.362f, 0f)
                lineToRelative(2.374f, -5.682f)
                arcToRelative(0.098f, 0.098f, 0f, false, false, -0.038f, -0.119f)
                close()
                moveTo(24f, 6.375f)
                arcToRelative(2.851f, 2.851f, 0f, false, true, -2.851f, 2.852f)
                arcToRelative(2.851f, 2.851f, 0f, false, true, -2.852f, -2.852f)
                arcToRelative(2.851f, 2.851f, 0f, false, true, 2.852f, -2.851f)
                arcTo(2.851f, 2.851f, 0f, false, true, 24f, 6.375f)
                close()
            }
        }.build()
        return _Wantedly!!
    }

@Suppress("ObjectPropertyName")
private var _Wantedly: ImageVector? = null
