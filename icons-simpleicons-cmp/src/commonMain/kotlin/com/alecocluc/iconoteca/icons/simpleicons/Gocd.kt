package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Gocd: ImageVector
    get() {
        if (_Gocd != null) {
            return _Gocd!!
        }
        _Gocd = ImageVector.Builder(
            name = "Gocd",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18.043f, 13.237f)
                lineToRelative(-8.907f, 5.935f)
                arcToRelative(1.47f, 1.47f, 0f, false, true, -0.823f, 0.25f)
                arcToRelative(1.449f, 1.449f, 0f, false, true, -0.696f, -0.173f)
                arcToRelative(1.48f, 1.48f, 0f, false, true, -0.784f, -1.308f)
                verticalLineTo(12f)
                arcToRelative(1.482f, 1.482f, 0f, true, true, 2.957f, 0f)
                verticalLineToRelative(3.163f)
                lineTo(14.537f, 12f)
                lineTo(7.478f, 7.304f)
                arcTo(1.49f, 1.49f, 0f, true, true, 9.13f, 4.823f)
                lineToRelative(8.913f, 5.94f)
                arcToRelative(1.492f, 1.492f, 0f, false, true, 0f, 2.474f)
                moveTo(12f, 0f)
                arcToRelative(12f, 12f, 0f, true, false, 12f, 12f)
                arcTo(12.012f, 12.012f, 0f, false, false, 12f, 0f)
            }
        }.build()
        return _Gocd!!
    }

@Suppress("ObjectPropertyName")
private var _Gocd: ImageVector? = null
