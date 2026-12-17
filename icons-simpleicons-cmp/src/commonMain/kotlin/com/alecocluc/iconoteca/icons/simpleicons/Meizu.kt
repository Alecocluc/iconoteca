package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Meizu: ImageVector
    get() {
        if (_Meizu != null) {
            return _Meizu!!
        }
        _Meizu = ImageVector.Builder(
            name = "Meizu",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20.045f, 18.818f)
                horizontalLineToRelative(3.546f)
                arcTo(0.41f, 0.41f, 0f, false, false, 24f, 18.41f)
                verticalLineToRelative(-3.545f)
                arcToRelative(0.41f, 0.41f, 0f, false, false, -0.41f, -0.41f)
                horizontalLineToRelative(-3.545f)
                arcToRelative(0.41f, 0.41f, 0f, false, false, -0.409f, 0.41f)
                verticalLineToRelative(3.545f)
                curveToRelative(0f, 0.226f, 0.184f, 0.41f, 0.41f, 0.41f)
                close()
                moveTo(13.8f, 12.11f)
                arcToRelative(0.095f, 0.095f, 0f, false, true, -0.163f, -0.068f)
                verticalLineTo(5.591f)
                arcToRelative(0.41f, 0.41f, 0f, false, false, -0.409f, -0.41f)
                horizontalLineTo(10.59f)
                arcToRelative(0.545f, 0.545f, 0f, false, false, -0.385f, 0.16f)
                lineTo(0.16f, 15.387f)
                arcToRelative(0.545f, 0.545f, 0f, false, false, -0.16f, 0.385f)
                verticalLineToRelative(2.638f)
                curveToRelative(0f, 0.226f, 0.183f, 0.41f, 0.41f, 0.41f)
                horizontalLineToRelative(2.637f)
                arcToRelative(0.547f, 0.547f, 0f, false, false, 0.385f, -0.16f)
                lineToRelative(6.769f, -6.769f)
                arcToRelative(0.096f, 0.096f, 0f, false, true, 0.163f, 0.068f)
                verticalLineToRelative(6.451f)
                curveToRelative(0f, 0.226f, 0.183f, 0.41f, 0.409f, 0.41f)
                horizontalLineToRelative(2.638f)
                arcToRelative(0.547f, 0.547f, 0f, false, false, 0.385f, -0.16f)
                lineTo(23.84f, 8.613f)
                arcTo(0.545f, 0.545f, 0f, false, false, 24f, 8.23f)
                verticalLineTo(5.59f)
                arcToRelative(0.41f, 0.41f, 0f, false, false, -0.41f, -0.41f)
                horizontalLineToRelative(-2.637f)
                arcToRelative(0.546f, 0.546f, 0f, false, false, -0.386f, 0.16f)
                close()
            }
        }.build()
        return _Meizu!!
    }

@Suppress("ObjectPropertyName")
private var _Meizu: ImageVector? = null
