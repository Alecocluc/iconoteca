package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Metafilter: ImageVector
    get() {
        if (_Metafilter != null) {
            return _Metafilter!!
        }
        _Metafilter = ImageVector.Builder(
            name = "Metafilter",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18.548f, 5.26f)
                lineToRelative(-0.87f, 4.894f)
                horizontalLineToRelative(3.558f)
                lineToRelative(-0.519f, 2.83f)
                horizontalLineToRelative(-3.592f)
                lineToRelative(-1.602f, 8.639f)
                horizontalLineToRelative(-2.857f)
                lineToRelative(3.586f, -19.248f)
                horizontalLineTo(24f)
                lineToRelative(-0.537f, 2.885f)
                horizontalLineToRelative(-4.915f)
                close()
                moveToRelative(-7.331f, -2.884f)
                lineTo(7.19f, 13.472f)
                verticalLineTo(2.376f)
                horizontalLineTo(3.581f)
                lineTo(0f, 21.624f)
                horizontalLineToRelative(2.452f)
                lineTo(5.198f, 6.728f)
                lineToRelative(-0.251f, 14.896f)
                horizontalLineToRelative(1.421f)
                lineToRelative(5.225f, -14.896f)
                lineToRelative(-2.786f, 14.896f)
                horizontalLineToRelative(2.48f)
                lineToRelative(3.581f, -19.248f)
                horizontalLineToRelative(-3.651f)
                close()
            }
        }.build()
        return _Metafilter!!
    }

@Suppress("ObjectPropertyName")
private var _Metafilter: ImageVector? = null
