package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Payhip: ImageVector
    get() {
        if (_Payhip != null) {
            return _Payhip!!
        }
        _Payhip = ImageVector.Builder(
            name = "Payhip",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.695f, 0f)
                arcTo(3.696f, 3.696f, 0f, false, false, 0f, 3.695f)
                verticalLineToRelative(12.92f)
                arcTo(7.384f, 7.384f, 0f, false, false, 7.385f, 24f)
                horizontalLineToRelative(12.92f)
                arcTo(3.696f, 3.696f, 0f, false, false, 24f, 20.305f)
                verticalLineTo(0f)
                horizontalLineTo(3.695f)
                close()
                moveToRelative(11.653f, 5.604f)
                arcToRelative(3.88f, 3.88f, 0f, false, true, 0.166f, 0f)
                arcToRelative(3.88f, 3.88f, 0f, false, true, 2.677f, 1.132f)
                arcToRelative(3.88f, 3.88f, 0f, false, true, 0f, 5.48f)
                lineToRelative(-0.36f, 0.356f)
                curveToRelative(-1.826f, -1.825f, -3.648f, -3.656f, -5.476f, -5.482f)
                lineToRelative(0.358f, -0.354f)
                arcToRelative(3.88f, 3.88f, 0f, false, true, 2.635f, -1.132f)
                close()
                moveToRelative(-6.627f, 0.125f)
                arcToRelative(3.88f, 3.88f, 0f, false, true, 2.566f, 1f)
                curveToRelative(2.068f, 2.062f, 4.127f, 4.133f, 6.192f, 6.199f)
                lineToRelative(-5.481f, 5.482f)
                lineToRelative(-6.19f, -6.203f)
                curveTo(3.549f, 9.7f, 5.346f, 5.702f, 8.722f, 5.729f)
                close()
                moveToRelative(-1.744f, 1.71f)
                arcToRelative(0.464f, 0.464f, 0f, false, false, -0.465f, 0.465f)
                verticalLineToRelative(1.817f)
                curveToRelative(0f, 0.256f, 0.208f, 0.463f, 0.465f, 0.463f)
                horizontalLineToRelative(1.816f)
                arcToRelative(0.464f, 0.464f, 0f, false, false, 0.463f, -0.463f)
                lineToRelative(0.008f, -1.817f)
                arcTo(0.464f, 0.464f, 0f, false, false, 8.8f, 7.44f)
                horizontalLineTo(6.977f)
                close()
            }
        }.build()
        return _Payhip!!
    }

@Suppress("ObjectPropertyName")
private var _Payhip: ImageVector? = null
