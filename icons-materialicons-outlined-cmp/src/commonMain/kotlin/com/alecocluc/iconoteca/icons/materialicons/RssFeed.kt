package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.RssFeed: ImageVector
    get() {
        if (_RssFeed != null) {
            return _RssFeed!!
        }
        _RssFeed = ImageVector.Builder(
            name = "RssFeed",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 17.82f)
                arcToRelative(2.18f, 2.18f, 0f, true, false, 4.36f, 0f)
                arcToRelative(2.18f, 2.18f, 0f, true, false, -4.36f, 0f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 4.44f)
                verticalLineToRelative(2.83f)
                curveToRelative(7.03f, 0f, 12.73f, 5.7f, 12.73f, 12.73f)
                horizontalLineToRelative(2.83f)
                curveToRelative(0f, -8.59f, -6.97f, -15.56f, -15.56f, -15.56f)
                close()
                moveToRelative(0f, 5.66f)
                verticalLineToRelative(2.83f)
                curveToRelative(3.9f, 0f, 7.07f, 3.17f, 7.07f, 7.07f)
                horizontalLineToRelative(2.83f)
                curveToRelative(0f, -5.47f, -4.43f, -9.9f, -9.9f, -9.9f)
                close()
            }
        }.build()
        return _RssFeed!!
    }

@Suppress("ObjectPropertyName")
private var _RssFeed: ImageVector? = null
