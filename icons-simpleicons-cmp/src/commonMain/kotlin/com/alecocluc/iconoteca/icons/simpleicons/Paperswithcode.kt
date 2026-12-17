package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Paperswithcode: ImageVector
    get() {
        if (_Paperswithcode != null) {
            return _Paperswithcode!!
        }
        _Paperswithcode = ImageVector.Builder(
            name = "Paperswithcode",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 2f)
                verticalLineToRelative(20f)
                horizontalLineToRelative(4.4f)
                verticalLineToRelative(-2.4f)
                horizontalLineToRelative(-2f)
                verticalLineTo(4.4f)
                horizontalLineToRelative(2f)
                verticalLineTo(2f)
                horizontalLineTo(0f)
                close()
                moveToRelative(19.6f, 0f)
                verticalLineToRelative(2.4f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(15.2f)
                horizontalLineToRelative(-2f)
                verticalLineTo(22f)
                horizontalLineTo(24f)
                verticalLineTo(2f)
                horizontalLineToRelative(-4.4f)
                close()
                moveToRelative(-16f, 3.6f)
                verticalLineToRelative(12.8f)
                horizontalLineTo(6f)
                verticalLineTo(5.6f)
                horizontalLineTo(3.6f)
                close()
                moveToRelative(7.2f, 0f)
                verticalLineToRelative(12.8f)
                horizontalLineToRelative(2.4f)
                verticalLineTo(5.6f)
                horizontalLineToRelative(-2.4f)
                close()
                moveToRelative(7.2f, 0f)
                verticalLineToRelative(12.8f)
                horizontalLineToRelative(2.4f)
                verticalLineTo(5.6f)
                horizontalLineTo(18f)
                close()
                moveToRelative(-10.8f, 0.8f)
                verticalLineToRelative(11.2f)
                horizontalLineToRelative(2.4f)
                verticalLineTo(6.4f)
                horizontalLineTo(7.2f)
                close()
                moveToRelative(7.2f, 0f)
                verticalLineToRelative(11.2f)
                horizontalLineToRelative(2.4f)
                verticalLineTo(6.4f)
                horizontalLineToRelative(-2.4f)
                close()
            }
        }.build()
        return _Paperswithcode!!
    }

@Suppress("ObjectPropertyName")
private var _Paperswithcode: ImageVector? = null
