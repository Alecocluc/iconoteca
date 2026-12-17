package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Lockers: ImageVector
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
                moveTo(192f, 80f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, 12f)
                horizontalLineTo(164f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -24f)
                horizontalLineToRelative(16f)
                arcTo(12f, 12f, 0f, false, true, 192f, 80f)
                close()
                moveToRelative(-12f, 28f)
                horizontalLineTo(164f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineToRelative(16f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                close()
                moveTo(76f, 92f)
                horizontalLineTo(92f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                horizontalLineTo(76f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                close()
                moveToRelative(16f, 16f)
                horizontalLineTo(76f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineTo(92f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                close()
                moveTo(228f, 48f)
                verticalLineTo(224f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                verticalLineTo(212f)
                horizontalLineTo(140f)
                verticalLineToRelative(12f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                verticalLineTo(212f)
                horizontalLineTo(52f)
                verticalLineToRelative(12f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                verticalLineTo(48f)
                arcTo(20f, 20f, 0f, false, true, 48f, 28f)
                horizontalLineTo(208f)
                arcTo(20f, 20f, 0f, false, true, 228f, 48f)
                close()
                moveTo(116f, 188f)
                verticalLineTo(52f)
                horizontalLineTo(52f)
                verticalLineTo(188f)
                close()
                moveToRelative(24f, 0f)
                horizontalLineToRelative(64f)
                verticalLineTo(52f)
                horizontalLineTo(140f)
                close()
            }
        }.build()
        return _Lockers!!
    }

@Suppress("ObjectPropertyName")
private var _Lockers: ImageVector? = null
