package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Activitypub: ImageVector
    get() {
        if (_Activitypub != null) {
            return _Activitypub!!
        }
        _Activitypub = ImageVector.Builder(
            name = "Activitypub",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.91f, 4.442f)
                lineTo(0f, 10.74f)
                verticalLineToRelative(2.52f)
                lineTo(8.727f, 8.22f)
                verticalLineToRelative(10.077f)
                lineToRelative(2.182f, 1.26f)
                close()
                moveTo(6.545f, 12f)
                lineToRelative(-4.364f, 2.52f)
                lineToRelative(4.364f, 2.518f)
                close()
                moveToRelative(6.545f, -2.52f)
                lineTo(17.455f, 12f)
                lineToRelative(-4.364f, 2.52f)
                close()
                moveToRelative(0f, -5.038f)
                lineTo(24f, 10.74f)
                verticalLineToRelative(2.52f)
                lineToRelative(-10.91f, 6.298f)
                verticalLineToRelative(-2.52f)
                lineTo(21.819f, 12f)
                lineTo(13.091f, 6.96f)
                close()
            }
        }.build()
        return _Activitypub!!
    }

@Suppress("ObjectPropertyName")
private var _Activitypub: ImageVector? = null
