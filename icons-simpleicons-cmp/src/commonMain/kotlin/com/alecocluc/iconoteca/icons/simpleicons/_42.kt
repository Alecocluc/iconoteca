package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons._42: ImageVector
    get() {
        if (__42 != null) {
            return __42!!
        }
        __42 = ImageVector.Builder(
            name = "_42",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19.581f, 16.851f)
                horizontalLineTo(24f)
                verticalLineToRelative(-4.439f)
                close()
                moveTo(24f, 3.574f)
                horizontalLineToRelative(-4.419f)
                verticalLineToRelative(4.42f)
                lineToRelative(-4.419f, 4.418f)
                verticalLineToRelative(4.44f)
                horizontalLineToRelative(4.419f)
                verticalLineToRelative(-4.44f)
                lineTo(24f, 7.993f)
                close()
                moveToRelative(-4.419f, 0f)
                horizontalLineToRelative(-4.419f)
                verticalLineToRelative(4.42f)
                close()
                moveToRelative(-6.324f, 8.838f)
                horizontalLineTo(4.419f)
                lineToRelative(8.838f, -8.838f)
                horizontalLineTo(8.838f)
                lineTo(0f, 12.412f)
                verticalLineToRelative(3.595f)
                horizontalLineToRelative(8.838f)
                verticalLineToRelative(4.419f)
                horizontalLineToRelative(4.419f)
                close()
            }
        }.build()
        return __42!!
    }

@Suppress("ObjectPropertyName")
private var __42: ImageVector? = null
