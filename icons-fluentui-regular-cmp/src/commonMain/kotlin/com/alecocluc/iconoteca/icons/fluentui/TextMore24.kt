package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TextMore24: ImageVector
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
                moveTo(9.75f, 2f)
                curveToRelative(0.3f, 0f, 0.57f, 0.18f, 0.7f, 0.46f)
                lineToRelative(6.96f, 16.43f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -2f, -0.89f)
                lineToRelative(-1.49f, -3.5f)
                horizontalLineTo(5.58f)
                lineToRelative(-2.14f, 5.04f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.38f, -0.58f)
                lineToRelative(7f, -16.5f)
                arcTo(0.75f, 0.75f, 0f, false, true, 9.75f, 2f)
                close()
                moveToRelative(3.53f, 11f)
                lineTo(9.75f, 4.67f)
                lineTo(6.22f, 13f)
                horizontalLineToRelative(7.06f)
                close()
                moveTo(12f, 20.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, -3f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 3f, 0f)
                close()
                moveToRelative(3.5f, 1.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 0f, -3f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, 3f)
                close()
                moveToRelative(5f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 0f, -3f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, 3f)
                close()
            }
        }.build()
        return _TextMore24!!
    }

@Suppress("ObjectPropertyName")
private var _TextMore24: ImageVector? = null
