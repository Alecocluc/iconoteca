package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Headphones: ImageVector
    get() {
        if (_Headphones != null) {
            return _Headphones!!
        }
        _Headphones = ImageVector.Builder(
            name = "Headphones",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(199.05f, 65.48f)
                arcTo(100.07f, 100.07f, 0f, false, false, 28f, 136f)
                verticalLineToRelative(56f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineTo(64f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(152f)
                arcToRelative(20f, 20f, 0f, false, false, -20f, -20f)
                horizontalLineTo(36.08f)
                arcTo(92f, 92f, 0f, false, true, 128f, 44f)
                horizontalLineToRelative(0.7f)
                arcToRelative(91.75f, 91.75f, 0f, false, true, 91.22f, 88f)
                horizontalLineTo(192f)
                arcToRelative(20f, 20f, 0f, false, false, -20f, 20f)
                verticalLineToRelative(40f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineToRelative(16f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(136f)
                arcTo(99.43f, 99.43f, 0f, false, false, 199.05f, 65.48f)
                close()
                moveTo(64f, 140f)
                arcToRelative(12f, 12f, 0f, false, true, 12f, 12f)
                verticalLineToRelative(40f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, 12f)
                horizontalLineTo(48f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, -12f)
                verticalLineTo(140f)
                close()
                moveToRelative(156f, 52f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, 12f)
                horizontalLineTo(192f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, -12f)
                verticalLineTo(152f)
                arcToRelative(12f, 12f, 0f, false, true, 12f, -12f)
                horizontalLineToRelative(28f)
                close()
            }
        }.build()
        return _Headphones!!
    }

@Suppress("ObjectPropertyName")
private var _Headphones: ImageVector? = null
