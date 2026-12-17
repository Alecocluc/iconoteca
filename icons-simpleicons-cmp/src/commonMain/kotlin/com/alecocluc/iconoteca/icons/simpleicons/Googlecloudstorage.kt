package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Googlecloudstorage: ImageVector
    get() {
        if (_Googlecloudstorage != null) {
            return _Googlecloudstorage!!
        }
        _Googlecloudstorage = ImageVector.Builder(
            name = "Googlecloudstorage",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(24f, 2.4f)
                verticalLineToRelative(8.4f)
                horizontalLineToRelative(-2.4f)
                verticalLineTo(2.4f)
                horizontalLineTo(24f)
                close()
                moveTo(0f, 10.8f)
                horizontalLineToRelative(2.4f)
                verticalLineTo(2.4f)
                horizontalLineTo(0f)
                verticalLineToRelative(8.4f)
                close()
                moveToRelative(3f, -8.4f)
                horizontalLineToRelative(18f)
                verticalLineToRelative(8.4f)
                horizontalLineTo(3f)
                verticalLineTo(2.4f)
                close()
                moveToRelative(12.6f, 4.2f)
                arcToRelative(1.8f, 1.8f, 0f, true, false, 3.6f, 0f)
                arcToRelative(1.8f, 1.8f, 0f, false, false, -3.6f, 0f)
                close()
                moveToRelative(-10.8f, 0.6f)
                horizontalLineTo(12f)
                verticalLineTo(6f)
                horizontalLineTo(4.8f)
                verticalLineToRelative(1.2f)
                close()
                moveToRelative(16.8f, 14.4f)
                horizontalLineTo(24f)
                verticalLineToRelative(-8.4f)
                horizontalLineToRelative(-2.4f)
                verticalLineToRelative(8.4f)
                close()
                moveTo(0f, 21.6f)
                horizontalLineToRelative(2.4f)
                verticalLineToRelative(-8.4f)
                horizontalLineTo(0f)
                verticalLineToRelative(8.4f)
                close()
                moveToRelative(3f, -8.4f)
                horizontalLineToRelative(18f)
                verticalLineToRelative(8.4f)
                horizontalLineTo(3f)
                verticalLineToRelative(-8.4f)
                close()
                moveToRelative(12.6f, 4.2f)
                arcToRelative(1.8f, 1.8f, 0f, true, false, 3.6f, 0f)
                arcToRelative(1.8f, 1.8f, 0f, false, false, -3.6f, 0f)
                close()
                moveTo(4.8f, 18f)
                horizontalLineTo(12f)
                verticalLineToRelative(-1.2f)
                horizontalLineTo(4.8f)
                verticalLineTo(18f)
                close()
            }
        }.build()
        return _Googlecloudstorage!!
    }

@Suppress("ObjectPropertyName")
private var _Googlecloudstorage: ImageVector? = null
