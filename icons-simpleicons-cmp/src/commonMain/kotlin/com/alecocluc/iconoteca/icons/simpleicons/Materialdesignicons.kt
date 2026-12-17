package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Materialdesignicons: ImageVector
    get() {
        if (_Materialdesignicons != null) {
            return _Materialdesignicons!!
        }
        _Materialdesignicons = ImageVector.Builder(
            name = "Materialdesignicons",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 0f)
                horizontalLineToRelative(7.2f)
                verticalLineToRelative(2.4f)
                horizontalLineToRelative(9.6f)
                verticalLineTo(0f)
                horizontalLineTo(24f)
                verticalLineToRelative(7.2f)
                horizontalLineToRelative(-2.4f)
                verticalLineToRelative(9.6f)
                horizontalLineTo(24f)
                verticalLineTo(24f)
                horizontalLineToRelative(-7.2f)
                verticalLineToRelative(-2.4f)
                horizontalLineTo(7.2f)
                verticalLineTo(24f)
                horizontalLineTo(0f)
                verticalLineToRelative(-7.2f)
                horizontalLineToRelative(2.4f)
                verticalLineTo(7.2f)
                horizontalLineTo(0f)
                verticalLineTo(0f)
                moveToRelative(16.8f, 7.2f)
                verticalLineTo(4.8f)
                horizontalLineTo(7.2f)
                verticalLineToRelative(2.4f)
                horizontalLineTo(4.8f)
                verticalLineToRelative(9.6f)
                horizontalLineToRelative(2.4f)
                verticalLineToRelative(2.4f)
                horizontalLineToRelative(9.6f)
                verticalLineToRelative(-2.4f)
                horizontalLineToRelative(2.4f)
                verticalLineTo(7.2f)
                moveTo(2.4f, 2.4f)
                verticalLineToRelative(2.4f)
                horizontalLineToRelative(2.4f)
                verticalLineTo(2.4f)
                moveToRelative(14.4f, 0f)
                verticalLineToRelative(2.4f)
                horizontalLineToRelative(2.4f)
                verticalLineTo(2.4f)
                moveTo(2.4f, 19.2f)
                verticalLineToRelative(2.4f)
                horizontalLineToRelative(2.4f)
                verticalLineToRelative(-2.4f)
                moveToRelative(14.4f, 0f)
                verticalLineToRelative(2.4f)
                horizontalLineToRelative(2.4f)
                verticalLineToRelative(-2.4f)
                close()
            }
        }.build()
        return _Materialdesignicons!!
    }

@Suppress("ObjectPropertyName")
private var _Materialdesignicons: ImageVector? = null
