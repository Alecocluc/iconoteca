package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Beatsbydre: ImageVector
    get() {
        if (_Beatsbydre != null) {
            return _Beatsbydre!!
        }
        _Beatsbydre = ImageVector.Builder(
            name = "Beatsbydre",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.0099f, 15.5996f)
                arcTo(3.5995f, 3.5995f, 0f, true, false, 8.4103f, 12f)
                arcToRelative(3.5995f, 3.5995f, 0f, false, false, 3.5996f, 3.5996f)
                close()
                moveToRelative(0f, -15.5981f)
                arcToRelative(11.9985f, 11.9985f, 0f, false, false, -3.5996f, 0.552f)
                verticalLineToRelative(6.6471f)
                arcTo(5.9992f, 5.9992f, 0f, true, true, 6.0106f, 12f)
                verticalLineTo(1.6033f)
                arcTo(11.9985f, 11.9985f, 0f, true, false, 12.01f, 0.0015f)
                close()
            }
        }.build()
        return _Beatsbydre!!
    }

@Suppress("ObjectPropertyName")
private var _Beatsbydre: ImageVector? = null
