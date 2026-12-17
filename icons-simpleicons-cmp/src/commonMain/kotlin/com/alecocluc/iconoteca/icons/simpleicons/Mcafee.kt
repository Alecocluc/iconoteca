package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Mcafee: ImageVector
    get() {
        if (_Mcafee != null) {
            return _Mcafee!!
        }
        _Mcafee = ImageVector.Builder(
            name = "Mcafee",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 4.8233f)
                lineTo(1.5793f, 0f)
                verticalLineToRelative(19.1767f)
                lineTo(12f, 24f)
                lineToRelative(10.4207f, -4.8233f)
                verticalLineTo(0f)
                close()
                moveToRelative(6.172f, 11.626f)
                lineToRelative(-6.143f, 2.8428f)
                lineToRelative(-6.1438f, -2.8429f)
                verticalLineTo(6.6894f)
                lineToRelative(6.1439f, 2.8418f)
                lineToRelative(6.1429f, -2.8418f)
                close()
            }
        }.build()
        return _Mcafee!!
    }

@Suppress("ObjectPropertyName")
private var _Mcafee: ImageVector? = null
