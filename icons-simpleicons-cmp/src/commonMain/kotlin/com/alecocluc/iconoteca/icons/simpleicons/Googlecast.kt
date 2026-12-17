package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Googlecast: ImageVector
    get() {
        if (_Googlecast != null) {
            return _Googlecast!!
        }
        _Googlecast = ImageVector.Builder(
            name = "Googlecast",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 18.5455f)
                verticalLineToRelative(3.2727f)
                horizontalLineToRelative(3.2727f)
                curveToRelative(0f, -1.811f, -1.4618f, -3.2727f, -3.2727f, -3.2727f)
                close()
                moveToRelative(0f, -4.3637f)
                verticalLineToRelative(2.1818f)
                curveToRelative(3.011f, 0f, 5.4545f, 2.4437f, 5.4545f, 5.4546f)
                horizontalLineToRelative(2.1819f)
                curveToRelative(0f, -4.2218f, -3.4146f, -7.6364f, -7.6364f, -7.6364f)
                close()
                moveToRelative(0f, -4.3636f)
                verticalLineTo(12f)
                curveToRelative(5.4218f, 0f, 9.8182f, 4.3964f, 9.8182f, 9.8182f)
                horizontalLineTo(12f)
                curveToRelative(0f, -6.6327f, -5.3782f, -12f, -12f, -12f)
                close()
                moveToRelative(21.8182f, -7.6364f)
                horizontalLineTo(2.1818f)
                curveTo(0.9818f, 2.1818f, 0f, 3.1636f, 0f, 4.3636f)
                verticalLineToRelative(3.2728f)
                horizontalLineToRelative(2.1818f)
                verticalLineTo(4.3636f)
                horizontalLineToRelative(19.6364f)
                verticalLineToRelative(15.2728f)
                horizontalLineToRelative(-7.6364f)
                verticalLineToRelative(2.1818f)
                horizontalLineToRelative(7.6364f)
                curveToRelative(1.2f, 0f, 2.1818f, -0.9818f, 2.1818f, -2.1818f)
                verticalLineTo(4.3636f)
                curveToRelative(0f, -1.2f, -0.9818f, -2.1818f, -2.1818f, -2.1818f)
                close()
            }
        }.build()
        return _Googlecast!!
    }

@Suppress("ObjectPropertyName")
private var _Googlecast: ImageVector? = null
