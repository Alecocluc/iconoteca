package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Regular.Money: ImageVector
    get() {
        if (_Money != null) {
            return _Money!!
        }
        _Money = ImageVector.Builder(
            name = "Money",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 88f)
                arcToRelative(40f, 40f, 0f, true, false, 40f, 40f)
                arcTo(40f, 40f, 0f, false, false, 128f, 88f)
                close()
                moveToRelative(0f, 64f)
                arcToRelative(24f, 24f, 0f, true, true, 24f, -24f)
                arcTo(24f, 24f, 0f, false, true, 128f, 152f)
                close()
                moveTo(240f, 56f)
                horizontalLineTo(16f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineTo(192f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, 8f)
                horizontalLineTo(240f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                verticalLineTo(64f)
                arcTo(8f, 8f, 0f, false, false, 240f, 56f)
                close()
                moveTo(193.65f, 184f)
                horizontalLineTo(62.35f)
                arcTo(56.78f, 56.78f, 0f, false, false, 24f, 145.65f)
                verticalLineToRelative(-35.3f)
                arcTo(56.78f, 56.78f, 0f, false, false, 62.35f, 72f)
                horizontalLineToRelative(131.3f)
                arcTo(56.78f, 56.78f, 0f, false, false, 232f, 110.35f)
                verticalLineToRelative(35.3f)
                arcTo(56.78f, 56.78f, 0f, false, false, 193.65f, 184f)
                close()
                moveTo(232f, 93.37f)
                arcTo(40.81f, 40.81f, 0f, false, true, 210.63f, 72f)
                horizontalLineTo(232f)
                close()
                moveTo(45.37f, 72f)
                arcTo(40.81f, 40.81f, 0f, false, true, 24f, 93.37f)
                verticalLineTo(72f)
                close()
                moveTo(24f, 162.63f)
                arcTo(40.81f, 40.81f, 0f, false, true, 45.37f, 184f)
                horizontalLineTo(24f)
                close()
                moveTo(210.63f, 184f)
                arcTo(40.81f, 40.81f, 0f, false, true, 232f, 162.63f)
                verticalLineTo(184f)
                close()
            }
        }.build()
        return _Money!!
    }

@Suppress("ObjectPropertyName")
private var _Money: ImageVector? = null
