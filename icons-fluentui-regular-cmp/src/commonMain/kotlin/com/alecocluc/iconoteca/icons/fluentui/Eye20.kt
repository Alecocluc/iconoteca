package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Eye20: ImageVector
    get() {
        if (_Eye20 != null) {
            return _Eye20!!
        }
        _Eye20 = ImageVector.Builder(
            name = "Eye20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.26f, 11.6f)
                arcTo(6.97f, 6.97f, 0f, false, true, 10f, 6f)
                curveToRelative(3.2f, 0f, 6.06f, 2.33f, 6.74f, 5.6f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.98f, -0.2f)
                arcTo(7.97f, 7.97f, 0f, false, false, 10f, 5f)
                arcToRelative(7.97f, 7.97f, 0f, false, false, -7.72f, 6.4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.98f, 0.2f)
                close()
                moveTo(10f, 8f)
                arcToRelative(3.5f, 3.5f, 0f, true, false, 0f, 7f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 0f, -7f)
                close()
                moveToRelative(-2.5f, 3.5f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, 5f, 0f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -5f, 0f)
                close()
            }
        }.build()
        return _Eye20!!
    }

@Suppress("ObjectPropertyName")
private var _Eye20: ImageVector? = null
