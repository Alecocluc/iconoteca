package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowDownLeft24: ImageVector
    get() {
        if (_ArrowDownLeft24 != null) {
            return _ArrowDownLeft24!!
        }
        _ArrowDownLeft24 = ImageVector.Builder(
            name = "ArrowDownLeft24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.25f, 21f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0f, -1.5f)
                horizontalLineTo(5.58f)
                lineToRelative(15.2f, -15.2f)
                arcToRelative(0.76f, 0.76f, 0f, false, false, -1.08f, -1.08f)
                lineTo(4.5f, 18.42f)
                verticalLineToRelative(-7.67f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineToRelative(9.5f)
                curveToRelative(0f, 0.42f, 0.33f, 0.75f, 0.75f, 0.75f)
                horizontalLineToRelative(9.5f)
                close()
            }
        }.build()
        return _ArrowDownLeft24!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowDownLeft24: ImageVector? = null
