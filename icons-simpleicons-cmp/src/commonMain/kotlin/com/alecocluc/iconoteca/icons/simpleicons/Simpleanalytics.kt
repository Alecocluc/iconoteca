package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Simpleanalytics: ImageVector
    get() {
        if (_Simpleanalytics != null) {
            return _Simpleanalytics!!
        }
        _Simpleanalytics = ImageVector.Builder(
            name = "Simpleanalytics",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(1.019f, 13.019f)
                horizontalLineToRelative(3.849f)
                verticalLineTo(24f)
                horizontalLineToRelative(-3.85f)
                close()
                moveToRelative(8.943f, -6.68f)
                horizontalLineToRelative(3.85f)
                verticalLineTo(24f)
                horizontalLineToRelative(-3.85f)
                close()
                moveTo(19.132f, 0f)
                horizontalLineToRelative(3.85f)
                verticalLineToRelative(24f)
                horizontalLineToRelative(-3.85f)
                close()
            }
        }.build()
        return _Simpleanalytics!!
    }

@Suppress("ObjectPropertyName")
private var _Simpleanalytics: ImageVector? = null
