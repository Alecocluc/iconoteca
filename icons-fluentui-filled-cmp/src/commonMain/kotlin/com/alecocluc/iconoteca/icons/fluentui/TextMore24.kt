package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TextMore24: ImageVector
    get() {
        if (_TextMore24 != null) {
            return _TextMore24!!
        }
        _TextMore24 = ImageVector.Builder(
            name = "TextMore24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.67f, 2.61f)
                arcToRelative(1f, 1f, 0f, false, false, -1.84f, 0f)
                lineToRelative(-6.75f, 16f)
                arcToRelative(1f, 1f, 0f, false, false, 1.84f, 0.78f)
                lineTo(5.77f, 15f)
                horizontalLineToRelative(7.96f)
                lineTo(15f, 18.05f)
                arcToRelative(2.51f, 2.51f, 0f, false, true, 2.49f, 0.95f)
                arcToRelative(1f, 1f, 0f, false, false, -0.08f, -0.39f)
                lineToRelative(-6.75f, -16f)
                close()
                moveTo(12.88f, 13f)
                horizontalLineTo(6.62f)
                lineToRelative(3.13f, -7.43f)
                lineTo(12.88f, 13f)
                close()
                moveToRelative(-2.38f, 9f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 0f, -3f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, 3f)
                close()
                moveToRelative(6.5f, -1.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, -3f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 3f, 0f)
                close()
                moveToRelative(5f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, -3f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 3f, 0f)
                close()
            }
        }.build()
        return _TextMore24!!
    }

@Suppress("ObjectPropertyName")
private var _TextMore24: ImageVector? = null
