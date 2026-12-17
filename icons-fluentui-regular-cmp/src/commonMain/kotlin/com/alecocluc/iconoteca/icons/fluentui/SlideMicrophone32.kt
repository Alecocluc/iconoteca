package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.SlideMicrophone32: ImageVector
    get() {
        if (_SlideMicrophone32 != null) {
            return _SlideMicrophone32!!
        }
        _SlideMicrophone32 = ImageVector.Builder(
            name = "SlideMicrophone32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(29.5f, 21f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                arcToRelative(6.5f, 6.5f, 0f, false, true, -5.5f, 6.42f)
                verticalLineToRelative(1.08f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                verticalLineToRelative(-1.08f)
                arcTo(6.5f, 6.5f, 0f, false, true, 17.5f, 22f)
                arcToRelative(1f, 1f, 0f, true, true, 2f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, true, false, 9f, 0f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                close()
                moveToRelative(-4f, -17f)
                arcTo(4.5f, 4.5f, 0f, false, true, 30f, 8.5f)
                verticalLineToRelative(11.05f)
                arcToRelative(2.51f, 2.51f, 0f, false, false, -1.5f, 0.16f)
                verticalLineTo(18.5f)
                curveToRelative(0f, -0.74f, -0.18f, -1.44f, -0.5f, -2.06f)
                verticalLineTo(8.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 25.5f, 6f)
                horizontalLineToRelative(-19f)
                arcTo(2.5f, 2.5f, 0f, false, false, 4f, 8.5f)
                verticalLineToRelative(15f)
                arcTo(2.5f, 2.5f, 0f, false, false, 6.5f, 26f)
                horizontalLineToRelative(10.57f)
                curveToRelative(0.44f, 0.75f, 1f, 1.43f, 1.64f, 2f)
                horizontalLineTo(6.5f)
                arcTo(4.5f, 4.5f, 0f, false, true, 2f, 23.5f)
                verticalLineToRelative(-15f)
                arcTo(4.5f, 4.5f, 0f, false, true, 6.5f, 4f)
                horizontalLineToRelative(19f)
                close()
                moveTo(24f, 15.5f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, 3f)
                verticalLineTo(22f)
                arcToRelative(3f, 3f, 0f, true, true, -6f, 0f)
                verticalLineToRelative(-3.5f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, -3f)
                close()
                moveTo(15f, 20f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineTo(9f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                horizontalLineToRelative(6f)
                close()
                moveToRelative(3f, -5f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineTo(9f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                horizontalLineToRelative(9f)
                close()
                moveToRelative(-2f, -5f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineTo(9f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                horizontalLineToRelative(7f)
                close()
            }
        }.build()
        return _SlideMicrophone32!!
    }

@Suppress("ObjectPropertyName")
private var _SlideMicrophone32: ImageVector? = null
