package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.GuestAdd24: ImageVector
    get() {
        if (_GuestAdd24 != null) {
            return _GuestAdd24!!
        }
        _GuestAdd24 = ImageVector.Builder(
            name = "GuestAdd24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.25f, 2f)
                curveTo(5.01f, 2f, 4f, 3f, 4f, 4.25f)
                verticalLineToRelative(15.5f)
                curveTo(4f, 20.99f, 5f, 22f, 6.25f, 22f)
                horizontalLineToRelative(6.56f)
                arcToRelative(6.48f, 6.48f, 0f, false, true, -1.8f, -4.08f)
                arcToRelative(4.08f, 4.08f, 0f, false, true, -1.85f, -0.77f)
                arcTo(2.97f, 2.97f, 0f, false, true, 8f, 14.75f)
                curveToRelative(0f, -0.97f, 0.78f, -1.75f, 1.75f, -1.75f)
                horizontalLineToRelative(3.06f)
                arcTo(6.48f, 6.48f, 0f, false, true, 20f, 11.5f)
                verticalLineTo(4.25f)
                curveTo(20f, 3.01f, 19f, 2f, 17.75f, 2f)
                horizontalLineTo(6.25f)
                close()
                moveTo(12f, 6.5f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, 0f, 5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 0f, -5f)
                close()
                moveToRelative(-1.75f, -3f)
                horizontalLineToRelative(3.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-3.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                close()
                moveTo(23f, 17.5f)
                arcToRelative(5.5f, 5.5f, 0f, true, false, -11f, 0f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, 11f, 0f)
                close()
                moveToRelative(-5f, 0.5f)
                verticalLineToRelative(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -1f, 0f)
                verticalLineTo(18f)
                horizontalLineToRelative(-2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineTo(17f)
                verticalLineToRelative(-2.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 1f, 0f)
                verticalLineTo(17f)
                horizontalLineToRelative(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineTo(18f)
                close()
            }
        }.build()
        return _GuestAdd24!!
    }

@Suppress("ObjectPropertyName")
private var _GuestAdd24: ImageVector? = null
