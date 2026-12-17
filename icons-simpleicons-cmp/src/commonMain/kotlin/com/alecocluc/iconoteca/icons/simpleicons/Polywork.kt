package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Polywork: ImageVector
    get() {
        if (_Polywork != null) {
            return _Polywork!!
        }
        _Polywork = ImageVector.Builder(
            name = "Polywork",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19.125f, 0f)
                horizontalLineTo(4.875f)
                arcTo(4.865f, 4.865f, 0f, false, false, 0f, 4.875f)
                verticalLineToRelative(14.25f)
                curveTo(0f, 21.825f, 2.175f, 24f, 4.875f, 24f)
                horizontalLineToRelative(6.6f)
                curveToRelative(2.7f, 0f, 4.875f, -2.175f, 4.875f, -4.875f)
                verticalLineTo(16.65f)
                horizontalLineToRelative(2.775f)
                curveToRelative(2.7f, 0f, 4.875f, -2.175f, 4.875f, -4.875f)
                verticalLineToRelative(-6.9f)
                curveTo(24f, 2.175f, 21.825f, 0f, 19.125f, 0f)
                close()
                moveTo(16.5f, 1.275f)
                horizontalLineToRelative(2.625f)
                arcToRelative(3.6f, 3.6f, 0f, false, true, 3.6f, 3.6f)
                verticalLineToRelative(2.7f)
                horizontalLineTo(16.5f)
                verticalLineToRelative(-6.3f)
                close()
                moveTo(15.075f, 9f)
                verticalLineToRelative(6.45f)
                horizontalLineTo(8.85f)
                verticalLineTo(9f)
                horizontalLineToRelative(6.225f)
                close()
                moveTo(8.85f, 1.2f)
                horizontalLineToRelative(6.225f)
                verticalLineToRelative(6.375f)
                horizontalLineTo(8.85f)
                verticalLineTo(1.2f)
                close()
                moveTo(1.275f, 4.8f)
                arcToRelative(3.6f, 3.6f, 0f, false, true, 3.6f, -3.6f)
                horizontalLineTo(7.5f)
                verticalLineToRelative(6.375f)
                horizontalLineTo(1.275f)
                verticalLineTo(4.8f)
                close()
                moveTo(7.5f, 9f)
                verticalLineToRelative(6.45f)
                horizontalLineTo(1.2f)
                verticalLineTo(9f)
                horizontalLineToRelative(6.3f)
                close()
                moveToRelative(0f, 13.725f)
                horizontalLineTo(4.8f)
                arcToRelative(3.6f, 3.6f, 0f, false, true, -3.6f, -3.6f)
                verticalLineTo(16.8f)
                horizontalLineToRelative(6.3f)
                verticalLineToRelative(5.925f)
                close()
                moveToRelative(7.575f, -3.525f)
                arcToRelative(3.6f, 3.6f, 0f, false, true, -3.6f, 3.6f)
                horizontalLineTo(8.85f)
                verticalLineToRelative(-5.925f)
                horizontalLineToRelative(6.225f)
                verticalLineTo(19.2f)
                close()
                moveToRelative(7.65f, -7.35f)
                arcToRelative(3.6f, 3.6f, 0f, false, true, -3.6f, 3.6f)
                horizontalLineTo(16.5f)
                verticalLineTo(9f)
                horizontalLineToRelative(6.225f)
                verticalLineToRelative(2.85f)
                close()
            }
        }.build()
        return _Polywork!!
    }

@Suppress("ObjectPropertyName")
private var _Polywork: ImageVector? = null
