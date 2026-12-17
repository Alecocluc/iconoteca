package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.FontIncrease24: ImageVector
    get() {
        if (_FontIncrease24 != null) {
            return _FontIncrease24!!
        }
        _FontIncrease24 = ImageVector.Builder(
            name = "FontIncrease24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15.2f, 5.75f)
                curveToRelative(0.27f, 0.31f, 0.75f, 0.33f, 1.05f, 0.05f)
                lineToRelative(2.25f, -2.04f)
                lineToRelative(2.25f, 2.04f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1f, -1.1f)
                lineTo(19f, 2.2f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1f, 0f)
                lineToRelative(-2.75f, 2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.05f, 1.05f)
                close()
                moveTo(12f, 4f)
                curveToRelative(0.3f, 0f, 0.58f, 0.19f, 0.7f, 0.47f)
                lineToRelative(5.75f, 14.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.4f, 0.56f)
                lineTo(15.25f, 15f)
                horizontalLineToRelative(-6.5f)
                lineToRelative(-1.8f, 4.53f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.4f, -0.56f)
                lineToRelative(5.75f, -14.5f)
                arcTo(0.75f, 0.75f, 0f, false, true, 12f, 4f)
                close()
                moveToRelative(-2.66f, 9.5f)
                horizontalLineToRelative(5.32f)
                lineTo(12f, 6.78f)
                lineTo(9.34f, 13.5f)
                close()
            }
        }.build()
        return _FontIncrease24!!
    }

@Suppress("ObjectPropertyName")
private var _FontIncrease24: ImageVector? = null
