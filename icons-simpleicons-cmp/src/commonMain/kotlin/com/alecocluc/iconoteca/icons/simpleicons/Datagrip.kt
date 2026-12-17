package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Datagrip: ImageVector
    get() {
        if (_Datagrip != null) {
            return _Datagrip!!
        }
        _Datagrip = ImageVector.Builder(
            name = "Datagrip",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 0f)
                verticalLineToRelative(24f)
                horizontalLineToRelative(24f)
                verticalLineTo(0f)
                close()
                moveToRelative(17.1797f, 2.9477f)
                arcToRelative(5.452f, 5.452f, 0f, false, true, 3.9047f, 1.364f)
                lineTo(19.7078f, 5.972f)
                arcToRelative(3.672f, 3.672f, 0f, false, false, -2.596f, -1.0086f)
                curveToRelative(-1.6f, 0f, -2.8555f, 1.408f, -2.8555f, 3.096f)
                verticalLineToRelative(0.0282f)
                curveToRelative(0f, 1.816f, 1.2517f, 3.1523f, 3.0117f, 3.1523f)
                arcToRelative(3.492f, 3.492f, 0f, false, false, 2.064f, -0.5921f)
                verticalLineTo(9.2234f)
                horizontalLineToRelative(-2.2f)
                verticalLineTo(7.336f)
                horizontalLineToRelative(4.3157f)
                verticalLineToRelative(4.3157f)
                arcToRelative(6.436f, 6.436f, 0f, false, true, -4.2438f, 1.5757f)
                curveToRelative(-3.096f, 0f, -5.2242f, -2.1797f, -5.2242f, -5.1117f)
                verticalLineToRelative(-0.0281f)
                arcToRelative(5.1f, 5.1f, 0f, false, true, 5.2f, -5.1398f)
                close()
                moveToRelative(-14.7438f, 0.1718f)
                horizontalLineToRelative(3.8758f)
                curveToRelative(3.12f, 0f, 5.2805f, 2.1439f, 5.2805f, 4.9399f)
                verticalLineToRelative(0.028f)
                curveToRelative(0f, 2.8f, -2.1605f, 4.968f, -5.2805f, 4.968f)
                horizontalLineTo(2.436f)
                close()
                moveToRelative(4.075f, 1.9688f)
                arcToRelative(2.852f, 2.852f, 0f, false, false, -0.1992f, 0.003f)
                horizontalLineTo(4.6203f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(1.6914f)
                arcTo(2.832f, 2.832f, 0f, false, false, 9.304f, 8.1235f)
                verticalLineToRelative(-0.036f)
                arcToRelative(2.852f, 2.852f, 0f, false, false, -2.793f, -2.9991f)
                close()
                moveToRelative(-4.303f, 14.407f)
                horizontalLineToRelative(9f)
                verticalLineToRelative(1.5f)
                horizontalLineToRelative(-9f)
                close()
            }
        }.build()
        return _Datagrip!!
    }

@Suppress("ObjectPropertyName")
private var _Datagrip: ImageVector? = null
