package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Barbell: ImageVector
    get() {
        if (_Barbell != null) {
            return _Barbell!!
        }
        _Barbell = ImageVector.Builder(
            name = "Barbell",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(244f, 116f)
                verticalLineTo(88f)
                arcToRelative(20f, 20f, 0f, false, false, -20f, -20f)
                horizontalLineTo(208f)
                verticalLineTo(64f)
                arcToRelative(20f, 20f, 0f, false, false, -20f, -20f)
                horizontalLineTo(164f)
                arcToRelative(20f, 20f, 0f, false, false, -20f, 20f)
                verticalLineToRelative(52f)
                horizontalLineTo(112f)
                verticalLineTo(64f)
                arcTo(20f, 20f, 0f, false, false, 92f, 44f)
                horizontalLineTo(68f)
                arcTo(20f, 20f, 0f, false, false, 48f, 64f)
                verticalLineToRelative(4f)
                horizontalLineTo(32f)
                arcTo(20f, 20f, 0f, false, false, 12f, 88f)
                verticalLineToRelative(28f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                verticalLineToRelative(28f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineTo(48f)
                verticalLineToRelative(4f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineTo(92f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(140f)
                horizontalLineToRelative(32f)
                verticalLineToRelative(52f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineToRelative(24f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineToRelative(-4f)
                horizontalLineToRelative(16f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(140f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                close()
                moveTo(36f, 164f)
                verticalLineTo(92f)
                horizontalLineTo(48f)
                verticalLineToRelative(72f)
                close()
                moveToRelative(52f, 24f)
                horizontalLineTo(72f)
                verticalLineTo(68f)
                horizontalLineTo(88f)
                close()
                moveToRelative(96f, 0f)
                horizontalLineTo(168f)
                verticalLineTo(68f)
                horizontalLineToRelative(16f)
                close()
                moveToRelative(36f, -24f)
                horizontalLineTo(208f)
                verticalLineTo(92f)
                horizontalLineToRelative(12f)
                close()
            }
        }.build()
        return _Barbell!!
    }

@Suppress("ObjectPropertyName")
private var _Barbell: ImageVector? = null
