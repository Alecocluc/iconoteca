package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Koyeb: ImageVector
    get() {
        if (_Koyeb != null) {
            return _Koyeb!!
        }
        _Koyeb = ImageVector.Builder(
            name = "Koyeb",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 12.822f)
                verticalLineTo(7.044f)
                lineTo(11.985f, 0.115f)
                lineTo(24f, 7.037f)
                verticalLineToRelative(5.77f)
                lineTo(11.992f, 5.892f)
                close()
                moveToRelative(11.985f, 1.114f)
                lineTo(1.92f, 19.759f)
                lineTo(0f, 18.645f)
                verticalLineToRelative(-3.557f)
                lineToRelative(11.985f, -6.93f)
                lineTo(24f, 15.089f)
                verticalLineToRelative(3.542f)
                lineToRelative(-1.92f, 1.13f)
                close()
                moveToRelative(-3.028f, 9.949f)
                lineTo(3.95f, 21.004f)
                lineToRelative(8.036f, -4.656f)
                lineToRelative(8.066f, 4.656f)
                lineToRelative(-5.009f, 2.88f)
                lineToRelative(-3.05f, -1.759f)
                close()
            }
        }.build()
        return _Koyeb!!
    }

@Suppress("ObjectPropertyName")
private var _Koyeb: ImageVector? = null
