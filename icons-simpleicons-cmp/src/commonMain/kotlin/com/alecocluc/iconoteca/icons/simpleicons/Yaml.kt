package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Yaml: ImageVector
    get() {
        if (_Yaml != null) {
            return _Yaml!!
        }
        _Yaml = ImageVector.Builder(
            name = "Yaml",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(0f, 0.97f)
                lineToRelative(4.111f, 6.453f)
                verticalLineToRelative(4.09f)
                horizontalLineToRelative(2.638f)
                verticalLineToRelative(-4.09f)
                lineTo(11.053f, 0.969f)
                horizontalLineTo(8.214f)
                lineTo(5.58f, 5.125f)
                lineTo(2.965f, 0.969f)
                close()
                moveToRelative(12.093f, 0.024f)
                lineToRelative(-4.47f, 10.544f)
                horizontalLineToRelative(2.114f)
                lineToRelative(0.97f, -2.345f)
                horizontalLineToRelative(4.775f)
                lineToRelative(0.804f, 2.345f)
                horizontalLineToRelative(2.26f)
                lineTo(14.255f, 0.994f)
                close()
                moveToRelative(1.133f, 2.225f)
                lineToRelative(1.463f, 3.87f)
                horizontalLineToRelative(-3.096f)
                close()
                moveToRelative(3.06f, 9.475f)
                verticalLineToRelative(10.29f)
                horizontalLineTo(24f)
                verticalLineToRelative(-2.199f)
                horizontalLineToRelative(-5.454f)
                verticalLineToRelative(-8.091f)
                close()
                moveToRelative(-12.175f, 0.002f)
                verticalLineToRelative(10.335f)
                horizontalLineToRelative(2.217f)
                verticalLineToRelative(-7.129f)
                lineToRelative(2.32f, 4.792f)
                horizontalLineToRelative(1.746f)
                lineToRelative(2.4f, -4.96f)
                verticalLineToRelative(7.295f)
                horizontalLineToRelative(2.127f)
                verticalLineTo(12.696f)
                horizontalLineToRelative(-2.904f)
                lineTo(9.44f, 17.37f)
                lineToRelative(-2.455f, -4.674f)
                close()
            }
        }.build()
        return _Yaml!!
    }

@Suppress("ObjectPropertyName")
private var _Yaml: ImageVector? = null
