package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Chalkboard: ImageVector
    get() {
        if (_Chalkboard != null) {
            return _Chalkboard!!
        }
        _Chalkboard = ImageVector.Builder(
            name = "Chalkboard",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(240f, 188f)
                horizontalLineToRelative(-4f)
                verticalLineTo(56f)
                arcToRelative(20f, 20f, 0f, false, false, -20f, -20f)
                horizontalLineTo(40f)
                arcTo(20f, 20f, 0f, false, false, 20f, 56f)
                verticalLineTo(188f)
                horizontalLineTo(16f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineTo(240f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                close()
                moveTo(44f, 60f)
                horizontalLineTo(212f)
                verticalLineTo(188f)
                horizontalLineTo(196f)
                verticalLineTo(160f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, -12f)
                horizontalLineTo(120f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, 12f)
                verticalLineToRelative(28f)
                horizontalLineTo(84f)
                verticalLineTo(100f)
                horizontalLineToRelative(88f)
                verticalLineToRelative(20f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineTo(88f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, -12f)
                horizontalLineTo(72f)
                arcTo(12f, 12f, 0f, false, false, 60f, 88f)
                verticalLineTo(188f)
                horizontalLineTo(44f)
                close()
                moveTo(172f, 188f)
                horizontalLineTo(132f)
                verticalLineTo(172f)
                horizontalLineToRelative(40f)
                close()
            }
        }.build()
        return _Chalkboard!!
    }

@Suppress("ObjectPropertyName")
private var _Chalkboard: ImageVector? = null
