package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Emoji32: ImageVector
    get() {
        if (_Emoji32 != null) {
            return _Emoji32!!
        }
        _Emoji32 = ImageVector.Builder(
            name = "Emoji32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 15f)
                arcToRelative(2f, 2f, 0f, true, false, 0f, -4f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, 4f)
                close()
                moveToRelative(10f, -2f)
                arcToRelative(2f, 2f, 0f, true, true, -4f, 0f)
                arcToRelative(2f, 2f, 0f, false, true, 4f, 0f)
                close()
                moveTo(9.55f, 19.1f)
                arcToRelative(1f, 1f, 0f, false, true, 1.34f, 0.45f)
                lineToRelative(0.04f, 0.06f)
                lineToRelative(0.17f, 0.26f)
                curveToRelative(0.17f, 0.22f, 0.44f, 0.53f, 0.84f, 0.85f)
                arcTo(6.3f, 6.3f, 0f, false, false, 16f, 22f)
                curveToRelative(2f, 0f, 3.29f, -0.66f, 4.06f, -1.28f)
                arcToRelative(4.76f, 4.76f, 0f, false, false, 1.05f, -1.17f)
                arcToRelative(1f, 1f, 0f, false, true, 1.78f, 0.9f)
                verticalLineToRelative(0.02f)
                arcToRelative(2.61f, 2.61f, 0f, false, true, -0.1f, 0.18f)
                lineToRelative(-0.3f, 0.42f)
                curveToRelative(-0.25f, 0.34f, -0.63f, 0.78f, -1.18f, 1.21f)
                arcTo(8.28f, 8.28f, 0f, false, true, 16f, 24f)
                curveToRelative(-2.5f, 0f, -4.21f, -0.84f, -5.31f, -1.72f)
                arcToRelative(6.76f, 6.76f, 0f, false, true, -1.57f, -1.8f)
                verticalLineToRelative(-0.02f)
                horizontalLineTo(9.1f)
                verticalLineToRelative(-0.01f)
                arcToRelative(1f, 1f, 0f, false, true, 0.44f, -1.34f)
                close()
                moveTo(16f, 2f)
                arcToRelative(14f, 14f, 0f, true, false, 0f, 28f)
                arcToRelative(14f, 14f, 0f, false, false, 0f, -28f)
                close()
                moveTo(4f, 16f)
                arcToRelative(12f, 12f, 0f, true, true, 24f, 0f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                close()
            }
        }.build()
        return _Emoji32!!
    }

@Suppress("ObjectPropertyName")
private var _Emoji32: ImageVector? = null
