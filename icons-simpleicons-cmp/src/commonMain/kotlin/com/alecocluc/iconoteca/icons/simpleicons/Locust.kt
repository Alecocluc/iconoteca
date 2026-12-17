package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Locust: ImageVector
    get() {
        if (_Locust != null) {
            return _Locust!!
        }
        _Locust = ImageVector.Builder(
            name = "Locust",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(21.425f, 6.348f)
                lineToRelative(0.725f, 0.731f)
                lineToRelative(-1.901f, 1.916f)
                lineToRelative(0.501f, 0.502f)
                lineToRelative(2.52f, -2.519f)
                lineToRelative(0.73f, 0.73f)
                lineToRelative(-2.519f, 2.52f)
                verticalLineToRelative(2.887f)
                lineToRelative(-1.65f, 1.65f)
                lineToRelative(-1.875f, -1.9f)
                verticalLineToRelative(1.064f)
                lineToRelative(3.674f, 3.723f)
                horizontalLineToRelative(-2.722f)
                lineToRelative(-6.514f, -6.514f)
                lineToRelative(5.684f, -2.612f)
                horizontalLineToRelative(1.187f)
                close()
                moveToRelative(-2.74f, 11.683f)
                horizontalLineToRelative(-3.924f)
                lineToRelative(-7.799f, -7.799f)
                lineToRelative(-2.038f, 7.799f)
                horizontalLineTo(2.012f)
                lineTo(4.948f, 6.783f)
                lineToRelative(0.157f, -0.076f)
                lineToRelative(1.517f, -0.738f)
                close()
                moveTo(2.137f, 15.85f)
                lineToRelative(-0.47f, 1.802f)
                horizontalLineTo(0f)
                verticalLineToRelative(-0.82f)
                close()
                moveToRelative(4.304f, -1.977f)
                lineToRelative(2.449f, -1.126f)
                lineToRelative(3.605f, 3.605f)
                lineToRelative(-3.008f, 1.3f)
                horizontalLineTo(5.454f)
                close()
            }
        }.build()
        return _Locust!!
    }

@Suppress("ObjectPropertyName")
private var _Locust: ImageVector? = null
