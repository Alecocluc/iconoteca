package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Graphql: ImageVector
    get() {
        if (_Graphql != null) {
            return _Graphql!!
        }
        _Graphql = ImageVector.Builder(
            name = "Graphql",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.002f, 0f)
                arcToRelative(2.138f, 2.138f, 0f, true, false, 0f, 4.277f)
                arcToRelative(2.138f, 2.138f, 0f, true, false, 0f, -4.277f)
                close()
                moveToRelative(8.54f, 4.931f)
                arcToRelative(2.138f, 2.138f, 0f, true, false, 0f, 4.277f)
                arcToRelative(2.138f, 2.138f, 0f, true, false, 0f, -4.277f)
                close()
                moveToRelative(0f, 9.862f)
                arcToRelative(2.138f, 2.138f, 0f, true, false, 0f, 4.277f)
                arcToRelative(2.138f, 2.138f, 0f, true, false, 0f, -4.277f)
                close()
                moveToRelative(-8.54f, 4.931f)
                arcToRelative(2.138f, 2.138f, 0f, true, false, 0f, 4.276f)
                arcToRelative(2.138f, 2.138f, 0f, true, false, 0f, -4.276f)
                close()
                moveToRelative(-8.542f, -4.93f)
                arcToRelative(2.138f, 2.138f, 0f, true, false, 0f, 4.276f)
                arcToRelative(2.138f, 2.138f, 0f, true, false, 0f, -4.277f)
                close()
                moveToRelative(0f, -9.863f)
                arcToRelative(2.138f, 2.138f, 0f, true, false, 0f, 4.277f)
                arcToRelative(2.138f, 2.138f, 0f, true, false, 0f, -4.277f)
                close()
                moveToRelative(8.542f, -3.378f)
                lineTo(2.953f, 6.777f)
                verticalLineToRelative(10.448f)
                lineToRelative(9.049f, 5.224f)
                lineToRelative(9.047f, -5.224f)
                verticalLineTo(6.777f)
                close()
                moveToRelative(0f, 1.601f)
                lineToRelative(7.66f, 13.27f)
                horizontalLineTo(4.34f)
                close()
                moveToRelative(-1.387f, 0.371f)
                lineTo(3.97f, 15.037f)
                verticalLineTo(7.363f)
                close()
                moveToRelative(2.774f, 0f)
                lineToRelative(6.646f, 3.838f)
                verticalLineToRelative(7.674f)
                close()
                moveTo(5.355f, 17.44f)
                horizontalLineToRelative(13.293f)
                lineToRelative(-6.646f, 3.836f)
                close()
            }
        }.build()
        return _Graphql!!
    }

@Suppress("ObjectPropertyName")
private var _Graphql: ImageVector? = null
