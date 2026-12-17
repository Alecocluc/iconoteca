package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PersonBoard32: ImageVector
    get() {
        if (_PersonBoard32 != null) {
            return _PersonBoard32!!
        }
        _PersonBoard32 = ImageVector.Builder(
            name = "PersonBoard32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.5f, 3f)
                arcTo(4.5f, 4.5f, 0f, false, false, 3f, 7.5f)
                verticalLineToRelative(13f)
                arcTo(4.5f, 4.5f, 0f, false, false, 7.5f, 25f)
                horizontalLineToRelative(13f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 4.5f, -4.5f)
                verticalLineToRelative(-13f)
                arcTo(4.5f, 4.5f, 0f, false, false, 20.5f, 3f)
                horizontalLineToRelative(-13f)
                close()
                moveTo(5f, 7.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 7.5f, 5f)
                horizontalLineToRelative(13f)
                arcTo(2.5f, 2.5f, 0f, false, true, 23f, 7.5f)
                verticalLineToRelative(13f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineToRelative(-13f)
                arcTo(2.5f, 2.5f, 0f, false, true, 5f, 20.5f)
                verticalLineToRelative(-13f)
                close()
                moveToRelative(6f, 21f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -3.75f, -2f)
                horizontalLineTo(21.5f)
                arcToRelative(5f, 5f, 0f, false, false, 5f, -5f)
                verticalLineTo(7.25f)
                curveToRelative(1.2f, 0.81f, 2f, 2.19f, 2f, 3.75f)
                verticalLineToRelative(10.5f)
                arcToRelative(7f, 7f, 0f, false, true, -7f, 7f)
                horizontalLineTo(11f)
                close()
                moveTo(7.5f, 16.37f)
                arcTo(2.37f, 2.37f, 0f, false, true, 9.88f, 14f)
                horizontalLineToRelative(8.24f)
                arcToRelative(2.37f, 2.37f, 0f, false, true, 2.38f, 2.38f)
                arcToRelative(4.6f, 4.6f, 0f, false, true, -2.04f, 3.9f)
                arcTo(7.85f, 7.85f, 0f, false, true, 14f, 21.5f)
                arcToRelative(7.85f, 7.85f, 0f, false, true, -4.46f, -1.22f)
                arcToRelative(4.6f, 4.6f, 0f, false, true, -2.04f, -3.9f)
                close()
                moveTo(9.88f, 16f)
                curveToRelative(-0.21f, 0f, -0.38f, 0.17f, -0.38f, 0.38f)
                arcToRelative(2.6f, 2.6f, 0f, false, false, 1.18f, 2.26f)
                curveToRelative(0.78f, 0.54f, 1.94f, 0.86f, 3.32f, 0.86f)
                reflectiveCurveToRelative(2.54f, -0.32f, 3.32f, -0.86f)
                arcToRelative(2.6f, 2.6f, 0f, false, false, 1.18f, -2.27f)
                curveToRelative(0f, -0.2f, -0.17f, -0.37f, -0.38f, -0.37f)
                horizontalLineTo(9.88f)
                close()
                moveToRelative(2.62f, -6.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 3f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -3f, 0f)
                close()
                moveTo(14f, 6f)
                arcToRelative(3.5f, 3.5f, 0f, true, false, 0f, 7f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 0f, -7f)
                close()
            }
        }.build()
        return _PersonBoard32!!
    }

@Suppress("ObjectPropertyName")
private var _PersonBoard32: ImageVector? = null
