package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Lockers: ImageVector
    get() {
        if (_Lockers != null) {
            return _Lockers!!
        }
        _Lockers = ImageVector.Builder(
            name = "Lockers",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(190f, 72f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, 6f)
                horizontalLineTo(160f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineToRelative(24f)
                arcTo(6f, 6f, 0f, false, true, 190f, 72f)
                close()
                moveToRelative(-6f, 26f)
                horizontalLineTo(160f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineToRelative(24f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                close()
                moveTo(72f, 78f)
                horizontalLineTo(96f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                horizontalLineTo(72f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                close()
                moveTo(96f, 98f)
                horizontalLineTo(72f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineTo(96f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                close()
                moveTo(222f, 48f)
                verticalLineTo(224f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                verticalLineTo(206f)
                horizontalLineTo(134f)
                verticalLineToRelative(18f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                verticalLineTo(206f)
                horizontalLineTo(46f)
                verticalLineToRelative(18f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                verticalLineTo(48f)
                arcTo(14f, 14f, 0f, false, true, 48f, 34f)
                horizontalLineTo(208f)
                arcTo(14f, 14f, 0f, false, true, 222f, 48f)
                close()
                moveTo(122f, 194f)
                verticalLineTo(46f)
                horizontalLineTo(48f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineTo(194f)
                close()
                moveToRelative(12f, 0f)
                horizontalLineToRelative(76f)
                verticalLineTo(48f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(134f)
                close()
            }
        }.build()
        return _Lockers!!
    }

@Suppress("ObjectPropertyName")
private var _Lockers: ImageVector? = null
