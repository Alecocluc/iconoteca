package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Hibernate: ImageVector
    get() {
        if (_Hibernate != null) {
            return _Hibernate!!
        }
        _Hibernate = ImageVector.Builder(
            name = "Hibernate",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.365f, 0f)
                lineTo(9.98f, 7.994f)
                horizontalLineToRelative(8.95f)
                lineTo(14.31f, 0f)
                horizontalLineTo(5.366f)
                close()
                moveToRelative(-0.431f, 0.248f)
                lineTo(0.46f, 7.994f)
                lineToRelative(4.613f, 8.008f)
                lineTo(9.55f, 8.24f)
                lineTo(4.934f, 0.248f)
                close()
                moveToRelative(13.992f, 7.75f)
                lineToRelative(-4.475f, 7.76f)
                lineToRelative(4.617f, 7.992f)
                lineToRelative(4.471f, -7.744f)
                lineToRelative(-4.613f, -8.008f)
                close()
                moveToRelative(-4.905f, 8.006f)
                lineToRelative(-8.95f, 0.002f)
                lineTo(9.688f, 24f)
                horizontalLineToRelative(8.946f)
                lineToRelative(-4.615f, -7.994f)
                lineToRelative(0.001f, -0.002f)
                close()
            }
        }.build()
        return _Hibernate!!
    }

@Suppress("ObjectPropertyName")
private var _Hibernate: ImageVector? = null
