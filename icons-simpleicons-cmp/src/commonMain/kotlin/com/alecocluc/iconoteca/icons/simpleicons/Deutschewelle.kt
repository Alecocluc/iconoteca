package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Deutschewelle: ImageVector
    get() {
        if (_Deutschewelle != null) {
            return _Deutschewelle!!
        }
        _Deutschewelle = ImageVector.Builder(
            name = "Deutschewelle",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.143f, 5.182f)
                arcTo(6.854f, 6.854f, 0f, false, false, 12f, 7.493f)
                arcToRelative(6.855f, 6.855f, 0f, false, false, -5.143f, -2.311f)
                curveTo(3.07f, 5.182f, 0f, 8.234f, 0f, 12f)
                curveToRelative(0f, 3.766f, 3.07f, 6.818f, 6.857f, 6.818f)
                arcTo(6.855f, 6.855f, 0f, false, false, 12f, 16.507f)
                arcToRelative(6.854f, 6.854f, 0f, false, false, 5.143f, 2.311f)
                curveTo(20.929f, 18.818f, 24f, 15.766f, 24f, 12f)
                curveToRelative(0f, -3.766f, -3.07f, -6.818f, -6.857f, -6.818f)
                close()
                moveToRelative(-6.04f, 10.05f)
                arcToRelative(5.349f, 5.349f, 0f, false, true, -4.246f, 2.086f)
                curveToRelative(-2.954f, 0f, -5.348f, -2.38f, -5.348f, -5.318f)
                curveToRelative(0f, -2.937f, 2.394f, -5.318f, 5.348f, -5.318f)
                curveToRelative(1.731f, 0f, 3.27f, 0.818f, 4.247f, 2.087f)
                arcTo(5.274f, 5.274f, 0f, false, true, 12.206f, 12f)
                arcToRelative(5.274f, 5.274f, 0f, false, true, -1.102f, 3.231f)
                close()
                moveToRelative(8.88f, -0.641f)
                horizontalLineToRelative(-1.608f)
                lineToRelative(-1.049f, -2.549f)
                lineToRelative(-1.025f, 2.549f)
                horizontalLineToRelative(-1.605f)
                lineToRelative(-1.661f, -5.182f)
                horizontalLineToRelative(1.833f)
                lineToRelative(0.779f, 2.602f)
                lineToRelative(0.972f, -2.602f)
                horizontalLineToRelative(1.434f)
                lineToRelative(0.973f, 2.602f)
                lineToRelative(0.778f, -2.602f)
                horizontalLineToRelative(1.841f)
                close()
                moveTo(7.058f, 9.273f)
                horizontalLineTo(4.083f)
                verticalLineToRelative(5.454f)
                horizontalLineToRelative(2.975f)
                curveToRelative(1.534f, 0f, 3.107f, -0.878f, 3.107f, -2.727f)
                curveToRelative(0f, -1.768f, -1.434f, -2.727f, -3.107f, -2.727f)
                close()
                moveToRelative(-0.161f, 3.874f)
                horizontalLineTo(5.729f)
                verticalLineToRelative(-2.318f)
                horizontalLineToRelative(1.168f)
                curveToRelative(1.062f, 0f, 1.44f, 0.59f, 1.44f, 1.159f)
                curveToRelative(0.001f, 0.561f, -0.375f, 1.159f, -1.44f, 1.159f)
                close()
            }
        }.build()
        return _Deutschewelle!!
    }

@Suppress("ObjectPropertyName")
private var _Deutschewelle: ImageVector? = null
