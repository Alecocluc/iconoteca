package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.UserFocus: ImageVector
    get() {
        if (_UserFocus != null) {
            return _UserFocus!!
        }
        _UserFocus = ImageVector.Builder(
            name = "UserFocus",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(222f, 48f)
                verticalLineTo(76f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                verticalLineTo(48f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(180f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineToRelative(28f)
                arcTo(14f, 14f, 0f, false, true, 222f, 48f)
                close()
                moveToRelative(-6f, 126f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, 6f)
                verticalLineToRelative(28f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(180f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineToRelative(28f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, -14f)
                verticalLineTo(180f)
                arcTo(6f, 6f, 0f, false, false, 216f, 174f)
                close()
                moveTo(76f, 210f)
                horizontalLineTo(48f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(180f)
                arcToRelative(6f, 6f, 0f, false, false, -12f, 0f)
                verticalLineToRelative(28f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, 14f)
                horizontalLineTo(76f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                close()
                moveTo(40f, 82f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, -6f)
                verticalLineTo(48f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineTo(76f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                horizontalLineTo(48f)
                arcTo(14f, 14f, 0f, false, false, 34f, 48f)
                verticalLineTo(76f)
                arcTo(6f, 6f, 0f, false, false, 40f, 82f)
                close()
                moveToRelative(136f, 92f)
                arcToRelative(6f, 6f, 0f, false, true, -4.8f, -2.4f)
                arcToRelative(54f, 54f, 0f, false, false, -86.4f, 0f)
                arcToRelative(6f, 6f, 0f, true, true, -9.6f, -7.2f)
                arcToRelative(65.65f, 65.65f, 0f, false, true, 29.69f, -22.26f)
                arcToRelative(38f, 38f, 0f, true, true, 46.22f, 0f)
                arcTo(65.65f, 65.65f, 0f, false, true, 180.8f, 164.4f)
                arcTo(6f, 6f, 0f, false, true, 176f, 174f)
                close()
                moveToRelative(-48f, -36f)
                arcToRelative(26f, 26f, 0f, true, false, -26f, -26f)
                arcTo(26f, 26f, 0f, false, false, 128f, 138f)
                close()
            }
        }.build()
        return _UserFocus!!
    }

@Suppress("ObjectPropertyName")
private var _UserFocus: ImageVector? = null
