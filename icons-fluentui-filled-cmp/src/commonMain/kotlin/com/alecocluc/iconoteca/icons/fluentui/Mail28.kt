package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Mail28: ImageVector
    get() {
        if (_Mail28 != null) {
            return _Mail28!!
        }
        _Mail28 = ImageVector.Builder(
            name = "Mail28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 7.75f)
                arcTo(3.75f, 3.75f, 0f, false, true, 5.75f, 4f)
                horizontalLineToRelative(16.5f)
                arcTo(3.75f, 3.75f, 0f, false, true, 26f, 7.75f)
                verticalLineToRelative(0.01f)
                lineToRelative(-12f, 6.15f)
                lineTo(2f, 7.76f)
                verticalLineToRelative(-0.01f)
                close()
                moveToRelative(0f, 1.7f)
                verticalLineToRelative(9.8f)
                arcTo(3.75f, 3.75f, 0f, false, false, 5.75f, 23f)
                horizontalLineToRelative(16.5f)
                arcTo(3.75f, 3.75f, 0f, false, false, 26f, 19.25f)
                verticalLineToRelative(-9.8f)
                lineToRelative(-11.66f, 5.97f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.68f, 0f)
                lineTo(2f, 9.45f)
                close()
            }
        }.build()
        return _Mail28!!
    }

@Suppress("ObjectPropertyName")
private var _Mail28: ImageVector? = null
