package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Emoji28: ImageVector
    get() {
        if (_Emoji28 != null) {
            return _Emoji28!!
        }
        _Emoji28 = ImageVector.Builder(
            name = "Emoji28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.5f, 13f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 0f, -3f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, 3f)
                close()
                moveTo(12f, 11.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, -3f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 3f, 0f)
                close()
                moveToRelative(-3.67f, 5.63f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.04f, 0.2f)
                arcToRelative(2.25f, 2.25f, 0f, false, false, 0.25f, 0.3f)
                arcTo(5.92f, 5.92f, 0f, false, false, 14f, 19.5f)
                arcToRelative(5.92f, 5.92f, 0f, false, false, 4.62f, -2.16f)
                lineToRelative(0.01f, -0.01f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.24f, 0.84f)
                lineToRelative(-0.01f, 0.02f)
                lineToRelative(-0.02f, 0.03f)
                arcToRelative(3.85f, 3.85f, 0f, false, true, -0.36f, 0.43f)
                arcTo(7.42f, 7.42f, 0f, false, true, 14f, 21f)
                arcToRelative(7.42f, 7.42f, 0f, false, true, -5.86f, -2.81f)
                verticalLineToRelative(-0.01f)
                horizontalLineToRelative(-0.01f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.2f, -1.05f)
                close()
                moveTo(14f, 2f)
                arcToRelative(12f, 12f, 0f, true, false, 0f, 24f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                close()
                moveTo(3.5f, 14f)
                arcToRelative(10.5f, 10.5f, 0f, true, true, 21f, 0f)
                arcToRelative(10.5f, 10.5f, 0f, false, true, -21f, 0f)
                close()
            }
        }.build()
        return _Emoji28!!
    }

@Suppress("ObjectPropertyName")
private var _Emoji28: ImageVector? = null
