package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Googlecloudcomposer: ImageVector
    get() {
        if (_Googlecloudcomposer != null) {
            return _Googlecloudcomposer!!
        }
        _Googlecloudcomposer = ImageVector.Builder(
            name = "Googlecloudcomposer",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.636f, 4.752f)
                horizontalLineToRelative(-6.42f)
                verticalLineTo(0f)
                horizontalLineToRelative(17.556f)
                verticalLineToRelative(4.728f)
                horizontalLineToRelative(-6.36f)
                verticalLineToRelative(6.396f)
                horizontalLineTo(9.636f)
                verticalLineTo(4.752f)
                close()
                moveToRelative(-6.42f, 1.692f)
                horizontalLineToRelative(4.74f)
                verticalLineToRelative(6.36f)
                horizontalLineToRelative(6.408f)
                verticalLineTo(24f)
                horizontalLineTo(9.636f)
                verticalLineToRelative(-6.42f)
                horizontalLineToRelative(-6.42f)
                verticalLineTo(6.444f)
                close()
                moveToRelative(12.84f, -0.012f)
                horizontalLineToRelative(4.728f)
                verticalLineTo(24f)
                horizontalLineToRelative(-4.728f)
                verticalLineTo(6.432f)
                close()
                moveTo(7.92f, 24f)
                horizontalLineTo(3.216f)
                verticalLineToRelative(-4.728f)
                horizontalLineTo(7.92f)
                verticalLineTo(24f)
                close()
            }
        }.build()
        return _Googlecloudcomposer!!
    }

@Suppress("ObjectPropertyName")
private var _Googlecloudcomposer: ImageVector? = null
