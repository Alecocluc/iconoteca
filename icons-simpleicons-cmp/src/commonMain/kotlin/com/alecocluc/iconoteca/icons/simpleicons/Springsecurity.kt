package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Springsecurity: ImageVector
    get() {
        if (_Springsecurity != null) {
            return _Springsecurity!!
        }
        _Springsecurity = ImageVector.Builder(
            name = "Springsecurity",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20.59f, 2.066f)
                lineTo(11.993f, 0f)
                lineTo(3.41f, 2.066f)
                verticalLineToRelative(6.612f)
                horizontalLineToRelative(4.557f)
                arcToRelative(3.804f, 3.804f, 0f, false, false, 0f, 0.954f)
                horizontalLineTo(3.41f)
                verticalLineToRelative(3.106f)
                curveTo(3.41f, 19.867f, 11.994f, 24f, 11.994f, 24f)
                reflectiveCurveToRelative(8.582f, -4.133f, 8.582f, -11.258f)
                verticalLineTo(9.635f)
                horizontalLineToRelative(-4.545f)
                arcToRelative(3.616f, 3.616f, 0f, false, false, 0f, -0.954f)
                horizontalLineToRelative(4.558f)
                close()
                moveTo(12f, 12.262f)
                horizontalLineToRelative(-0.006f)
                arcToRelative(3.109f, 3.109f, 0f, true, true, 0.006f, 0f)
                close()
                moveToRelative(-0.006f, -4.579f)
                arcToRelative(0.804f, 0.804f, 0f, false, false, -0.37f, 1.52f)
                verticalLineToRelative(0.208f)
                lineToRelative(0.238f, 0.237f)
                verticalLineToRelative(0.159f)
                lineToRelative(0.159f, 0.159f)
                verticalLineToRelative(0.159f)
                lineToRelative(-0.14f, 0.14f)
                lineToRelative(0.15f, 0.246f)
                verticalLineToRelative(0.159f)
                lineToRelative(-0.16f, 0.189f)
                lineToRelative(0.223f, 0.222f)
                lineToRelative(0.246f, -0.246f)
                verticalLineTo(9.218f)
                arcToRelative(0.804f, 0.804f, 0f, false, false, -0.346f, -1.535f)
                close()
                moveToRelative(0f, 0.836f)
                arcToRelative(0.299f, 0.299f, 0f, true, true, 0.298f, -0.299f)
                arcToRelative(0.299f, 0.299f, 0f, false, true, -0.298f, 0.3f)
                close()
            }
        }.build()
        return _Springsecurity!!
    }

@Suppress("ObjectPropertyName")
private var _Springsecurity: ImageVector? = null
