package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Lockers: ImageVector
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
                moveTo(188f, 72f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(160f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                horizontalLineToRelative(24f)
                arcTo(4f, 4f, 0f, false, true, 188f, 72f)
                close()
                moveToRelative(-4f, 28f)
                horizontalLineTo(160f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineToRelative(24f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                close()
                moveTo(72f, 76f)
                horizontalLineTo(96f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                horizontalLineTo(72f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                close()
                moveToRelative(24f, 24f)
                horizontalLineTo(72f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineTo(96f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                close()
                moveTo(220f, 48f)
                verticalLineTo(224f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                verticalLineTo(204f)
                horizontalLineTo(132f)
                verticalLineToRelative(20f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                verticalLineTo(204f)
                horizontalLineTo(44f)
                verticalLineToRelative(20f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                verticalLineTo(48f)
                arcTo(12f, 12f, 0f, false, true, 48f, 36f)
                horizontalLineTo(208f)
                arcTo(12f, 12f, 0f, false, true, 220f, 48f)
                close()
                moveTo(124f, 196f)
                verticalLineTo(44f)
                horizontalLineTo(48f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineTo(196f)
                close()
                moveToRelative(8f, 0f)
                horizontalLineToRelative(80f)
                verticalLineTo(48f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, -4f)
                horizontalLineTo(132f)
                close()
            }
        }.build()
        return _Lockers!!
    }

@Suppress("ObjectPropertyName")
private var _Lockers: ImageVector? = null
