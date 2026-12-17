package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Gavel32: ImageVector
    get() {
        if (_Gavel32 != null) {
            return _Gavel32!!
        }
        _Gavel32 = ImageVector.Builder(
            name = "Gavel32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.43f, 3.15f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, 5.35f, 0.48f)
                lineToRelative(0.48f, 0.7f)
                lineToRelative(-8.75f, 8.74f)
                lineToRelative(-0.53f, -0.32f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -0.67f, -5.47f)
                lineToRelative(4.12f, -4.13f)
                close()
                moveToRelative(-1.15f, 10.98f)
                lineToRelative(3.28f, 1.97f)
                arcToRelative(1f, 1f, 0f, false, true, 0.34f, 0.34f)
                lineToRelative(1.78f, 2.97f)
                lineToRelative(7.93f, -7.93f)
                lineToRelative(-2.75f, -2.09f)
                arcToRelative(1f, 1f, 0f, false, true, -0.22f, -0.22f)
                lineToRelative(-2.22f, -3.18f)
                lineToRelative(-8.14f, 8.14f)
                close()
                moveToRelative(7.02f, 7.97f)
                lineToRelative(-0.56f, -0.92f)
                lineToRelative(8.48f, -8.48f)
                lineToRelative(1.28f, 0.97f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, 0.28f, 5.34f)
                lineToRelative(-4.08f, 3.84f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -5.4f, -0.75f)
                close()
                moveToRelative(-6.95f, -5.6f)
                lineTo(3.69f, 25f)
                arcTo(2.35f, 2.35f, 0f, true, false, 7f, 28.35f)
                lineToRelative(8.57f, -8.57f)
                lineToRelative(-1.25f, -2.08f)
                lineToRelative(-1.96f, -1.18f)
                close()
                moveTo(19f, 26f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(-2f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(11.33f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineTo(26f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineToRelative(-7f)
                close()
            }
        }.build()
        return _Gavel32!!
    }

@Suppress("ObjectPropertyName")
private var _Gavel32: ImageVector? = null
