package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Previous16: ImageVector
    get() {
        if (_Previous16 != null) {
            return _Previous16!!
        }
        _Previous16 = ImageVector.Builder(
            name = "Previous16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                verticalLineToRelative(11f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineToRelative(-11f)
                close()
                moveTo(14f, 3f)
                arcToRelative(1f, 1f, 0f, false, false, -1.58f, -0.81f)
                lineToRelative(-7f, 4.96f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 1.63f)
                lineToRelative(7f, 5.03f)
                arcToRelative(1f, 1f, 0f, false, false, 1.58f, -0.8f)
                verticalLineTo(3f)
                close()
                moveTo(6f, 7.96f)
                lineTo(13f, 3f)
                verticalLineToRelative(10f)
                lineTo(6f, 7.96f)
                close()
            }
        }.build()
        return _Previous16!!
    }

@Suppress("ObjectPropertyName")
private var _Previous16: ImageVector? = null
