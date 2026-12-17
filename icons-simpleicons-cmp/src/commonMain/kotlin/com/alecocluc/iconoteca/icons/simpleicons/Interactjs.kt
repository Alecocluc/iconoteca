package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Interactjs: ImageVector
    get() {
        if (_Interactjs != null) {
            return _Interactjs!!
        }
        _Interactjs = ImageVector.Builder(
            name = "Interactjs",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.382f, 0.01f)
                curveTo(12.255f, 0.006f, 12.128f, 0f, 12f, 0f)
                arcTo(11.999f, 11.999f, 0f, false, false, 1.804f, 18.327f)
                lineToRelative(9.911f, -17.17f)
                close()
                moveToRelative(7.097f, 19.686f)
                lineTo(11.201f, 5.121f)
                lineTo(2.788f, 19.689f)
                lineToRelative(0.007f, 0.007f)
                horizontalLineToRelative(16.684f)
                close()
                moveToRelative(0.184f, 1.538f)
                horizontalLineTo(4.337f)
                arcToRelative(11.998f, 11.998f, 0f, false, false, 15.326f, 0f)
                close()
                moveToRelative(2.917f, -3.568f)
                arcTo(11.999f, 11.999f, 0f, false, false, 12.382f, 0.01f)
                lineToRelative(0.667f, 1.148f)
                close()
                moveTo(12.383f, 0.009f)
                lineToRelative(-0.001f, 0.001f)
                horizontalLineToRelative(0.001f)
                verticalLineTo(0.009f)
                close()
            }
        }.build()
        return _Interactjs!!
    }

@Suppress("ObjectPropertyName")
private var _Interactjs: ImageVector? = null
