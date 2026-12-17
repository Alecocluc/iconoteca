package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Androidauto: ImageVector
    get() {
        if (_Androidauto != null) {
            return _Androidauto!!
        }
        _Androidauto = ImageVector.Builder(
            name = "Androidauto",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 0f)
                curveToRelative(-0.6f, 0f, -1.11f, 0.32f, -1.39f, 0.8f)
                lineTo(0.48f, 18.4f)
                arcToRelative(1.6f, 1.6f, 0f, false, false, 1.39f, 2.4f)
                horizontalLineToRelative(2f)
                lineToRelative(7.7f, -13.58f)
                lineToRelative(0.43f, -0.77f)
                lineToRelative(8.13f, 14.35f)
                horizontalLineToRelative(2f)
                arcToRelative(1.6f, 1.6f, 0f, false, false, 1.39f, -2.4f)
                lineTo(13.39f, 0.8f)
                arcTo(1.6f, 1.6f, 0f, false, false, 12f, 0f)
                close()
                moveToRelative(0f, 7.47f)
                lineToRelative(-9.07f, 16f)
                lineToRelative(0.54f, 0.53f)
                lineTo(12f, 20.8f)
                lineToRelative(8.53f, 3.2f)
                lineToRelative(0.54f, -0.53f)
                close()
            }
        }.build()
        return _Androidauto!!
    }

@Suppress("ObjectPropertyName")
private var _Androidauto: ImageVector? = null
